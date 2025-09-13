package com.dayaeyak.payment.domain.payment;

import com.dayaeyak.common.entity.BaseEntity;
import com.dayaeyak.payment.domain.payment.dto.request.PaymentCreateRequestDto;
import com.dayaeyak.payment.domain.payment.dto.request.PaymentUpdateResponseDto;
import com.dayaeyak.payment.domain.payment.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "payments")
@Entity
public class Payment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "booking_id", nullable = false)
    private Long bookingId;

    @Column(name = "status", nullable = false)
    private PaymentStatus status;

    @Column(name = "fee", nullable = false)
    private Integer fee;

    public Payment(PaymentCreateRequestDto requestDto) {
        this.bookingId = requestDto.bookingId();
        this.status = requestDto.status();
        this.fee = requestDto.fee();
    }


    public void update(PaymentUpdateResponseDto requestDto) {
        if (requestDto.bookingId() != null) {
            this.bookingId = requestDto.bookingId();
        }
        if (requestDto.status() != null) {
            this.status = requestDto.status();
        }
        if (requestDto.fee() != null) {
            this.fee = requestDto.fee();
        }
       
    }
}
