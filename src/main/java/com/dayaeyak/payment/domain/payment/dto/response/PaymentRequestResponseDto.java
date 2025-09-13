package com.dayaeyak.payment.domain.payment.dto.response;

import com.dayaeyak.payment.domain.payment.Payment;
import com.dayaeyak.payment.domain.payment.enums.PaymentStatus;

import java.time.LocalDateTime;

public record PaymentRequestResponseDto(
        Long paymentId,
        PaymentStatus paymentStatus,
        Integer fee,
        LocalDateTime created_at,
        LocalDateTime updated_at,
        LocalDateTime delete_at
) {

    public static PaymentRequestResponseDto from (Payment payment){
        return new  PaymentRequestResponseDto(
                payment.getId(),
                payment.getStatus(),
                payment.getFee(),
                payment.getCreatedAt(),
                payment.getUpdatedAt(),
                payment.getDeletedAt());
    }


}
