package com.dayaeyak.payment.domain.payment;

import com.dayaeyak.payment.domain.payment.dto.request.PaymentCreateRequestDto;
import com.dayaeyak.payment.domain.payment.dto.request.PaymentUpdateResponseDto;
import com.dayaeyak.payment.domain.payment.dto.response.PaymentCreateResponseDto;
import com.dayaeyak.payment.domain.payment.dto.response.PaymentFindResponseDto;
import com.dayaeyak.payment.domain.payment.dto.response.PaymentRequestResponseDto;
import com.dayaeyak.payment.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ApiResponse<PaymentCreateResponseDto>> createPayment(
            @RequestBody PaymentCreateRequestDto requestDto ) {
        return ApiResponse.success(HttpStatus.CREATED, paymentService.createPayment(requestDto));
    }

    @GetMapping("/{paymentId}")
    public ResponseEntity<ApiResponse<PaymentFindResponseDto>> findPayment(@PathVariable Long paymentId ) {
        return ApiResponse.success(HttpStatus.OK, paymentService.findPaymentById(paymentId));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PaymentFindResponseDto>>> findBookings(){
        return ApiResponse.success(HttpStatus.OK, paymentService.findPayments());
    }

    @PatchMapping("/{paymentId}")
    public ResponseEntity<ApiResponse<PaymentUpdateResponseDto>> updatePayment(
            @PathVariable Long paymentId, @RequestBody PaymentUpdateResponseDto requestDto) {
        paymentService.updatePayment(paymentId,requestDto);
        return ApiResponse.success(HttpStatus.OK, "수정이 완료되었습니다.");
    }

    @DeleteMapping("/{paymentId}")
    public ResponseEntity<ApiResponse<PaymentFindResponseDto>> deletePayment(@PathVariable Long paymentId) {
        paymentService.deletePayment(paymentId);
        return ApiResponse.success(HttpStatus.OK,"삭제가 완료되었습니다" );
    }

    @PostMapping("/request")
    public ResponseEntity<ApiResponse<PaymentRequestResponseDto>> requestPayment(
            @RequestBody PaymentCreateRequestDto requestDto
    ){
        return ApiResponse.success(HttpStatus.OK,"결제가 처리 되었습니다.",paymentService.requestPayment(requestDto));
    }

    @PostMapping("/refund/{bookingId}")
    public ResponseEntity<ApiResponse<Boolean>> refundPayment(@PathVariable Long bookingId){
        return ApiResponse.success(HttpStatus.OK, "취소 및 환불 처리가 완료되었습니다.",paymentService.refundPayment(bookingId));
    }


}
