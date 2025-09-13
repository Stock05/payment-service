package com.dayaeyak.payment.domain.payment.dto.request;

import com.dayaeyak.payment.domain.payment.enums.PaymentStatus;

public record PaymentUpdateResponseDto(
        Long bookingId,
        PaymentStatus status,
        Integer fee
) {
}
