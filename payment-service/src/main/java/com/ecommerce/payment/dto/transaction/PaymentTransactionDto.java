package com.ecommerce.payment.dto.transaction;

import com.ecommerce.payment.enums.PaymentTransactionStatus;
import com.ecommerce.payment.enums.PaymentTransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentTransactionDto {

    private String id;
    private String paymentId;
    private String transactionReference;
    private PaymentTransactionType transactionType;
    private PaymentTransactionStatus status;
}