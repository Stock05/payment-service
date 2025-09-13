package com.dayaeyak.payment.domain.payment.dto.response;

import com.dayaeyak.payment.domain.payment.Payment;

public record PaymentCreateResponseDto(
        Long id
) {
    public static PaymentCreateResponseDto from(Payment payment) {
        return new PaymentCreateResponseDto(payment.getId());
    }

}
