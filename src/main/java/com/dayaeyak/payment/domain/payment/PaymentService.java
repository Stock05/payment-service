package com.dayaeyak.payment.domain.payment;

import com.dayaeyak.payment.domain.payment.dto.request.PaymentCreateRequestDto;
import com.dayaeyak.payment.domain.payment.dto.request.PaymentUpdateResponseDto;
import com.dayaeyak.payment.domain.payment.dto.response.PaymentCreateResponseDto;
import com.dayaeyak.payment.domain.payment.dto.response.PaymentFindResponseDto;
import com.dayaeyak.payment.domain.payment.dto.response.PaymentRequestResponseDto;
import com.dayaeyak.payment.domain.payment.enums.PaymentStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    private Payment findPayment(Long paymentId){
        return paymentRepository.findById(paymentId).orElseThrow(() -> new RuntimeException("예약을 찾을수 없습니다: " + paymentId));
    }

    @Transactional
    public PaymentCreateResponseDto createPayment(PaymentCreateRequestDto requestDto) {
        Payment payment = new Payment(requestDto);
        paymentRepository.save(payment);
        return PaymentCreateResponseDto.from(payment);
    }

    public PaymentFindResponseDto findPaymentById(Long paymentId) {
        Payment payment = findPayment(paymentId);
        return PaymentFindResponseDto.from(payment);
    }

    public List<PaymentFindResponseDto> findPayments() {
        return paymentRepository.findAll().stream().map(PaymentFindResponseDto::from).collect(Collectors.toList());
    }

    @Transactional
    public void updatePayment(Long paymentId, PaymentUpdateResponseDto requestDto) {
        Payment payment = findPayment(paymentId);
        payment.update(requestDto);
    }

    @Transactional
    public void deletePayment(Long paymentId) {
        Payment payment = findPayment(paymentId);
        payment.delete();
    }

    @Transactional
    public PaymentRequestResponseDto requestPayment(PaymentCreateRequestDto requestDto) {

        // 결제 생성
        Payment payment = new Payment(requestDto);
        paymentRepository.save(payment);

        boolean success = callFakePG(requestDto);

        if (success) {
            payment.setStatus(PaymentStatus.COMPLETED);

        } else {
            payment.setStatus(PaymentStatus.FAILED);
        }

        return PaymentRequestResponseDto.from(payment);
    }

    private boolean callFakePG(PaymentCreateRequestDto dto) {
        // 실제 PG 연동 대신 시뮬레이션
        return true;
    }
    @Transactional
    public boolean refundPayment(Long bookingId) {
        Payment payment = paymentRepository.findByBookingId(bookingId)
                .orElseThrow(() -> new RuntimeException("해당 예약에 대한 결제 정보가 없습니다: " + bookingId));
        payment.setStatus(PaymentStatus.CANCELLED);

        return true;
    }
}
