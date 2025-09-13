package com.dayaeyak.payment.domain.payment.dto.request;

import com.dayaeyak.payment.domain.payment.enums.PaymentStatus;

public record PaymentCreateRequestDto(
        Long bookingId,
        PaymentStatus status,
        int fee
) {

}
