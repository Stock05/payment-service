package com.dayaeyak.payment.domain.payment.dto.response;

import com.dayaeyak.payment.domain.payment.Payment;
import com.dayaeyak.payment.domain.payment.enums.PaymentStatus;

import java.time.LocalDateTime;

public record PaymentFindResponseDto(
        Long id,
        Long bookingId,
        PaymentStatus status,
        int fee,
        LocalDateTime created_at,
        LocalDateTime updated_at,
        LocalDateTime delete_at
) {


    public static PaymentFindResponseDto from(Payment payment) {
        return new PaymentFindResponseDto(
                payment.getId(),
                payment.getBookingId(),
                payment.getStatus(),
                payment.getFee(),
                payment.getCreatedAt(),
                payment.getUpdatedAt(),
                payment.getDeletedAt());

    }
}
