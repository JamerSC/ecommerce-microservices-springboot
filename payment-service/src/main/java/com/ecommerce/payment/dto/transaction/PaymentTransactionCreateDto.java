package com.ecommerce.payment.dto.transaction;

import com.ecommerce.payment.enums.PaymentTransactionStatus;
import com.ecommerce.payment.enums.PaymentTransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentTransactionCreateDto {

    @NotBlank(message = "Payment ID is required")
    private String paymentId;

    @NotBlank(message = "Transaction reference is required")
    @Size(max = 100, message = "Transaction reference cannot exceed 100 characters")
    private String transactionReference;

    @NotBlank(message = "Transaction type is required")
    @Size(max = 50, message = "Transaction type cannot exceed 50 characters")
    private PaymentTransactionType transactionType;

    @NotBlank(message = "Transaction status is required")
    @Size(max = 50, message = "Transaction status cannot exceed 50 characters")
    private PaymentTransactionStatus status;
}