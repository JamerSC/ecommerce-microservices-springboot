package com.ecommerce.payment.dto.payment;

import com.ecommerce.payment.enums.PaymentStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDto {

    private String id;
    private String orderId;
    private String customerId;

    private BigDecimal totalAmount;
    private String currency;
    private String provider;

    // Safe payment information
    private String paymentReference;
    private String paymentMethod;
    private String cardLastFour;

    private PaymentStatus status;

    private String paidBy;
    private OffsetDateTime paymentAt;

    private String updatedBy;
    private OffsetDateTime updatedAt;
}