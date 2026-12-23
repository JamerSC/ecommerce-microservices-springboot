package com.ecommerce.payment.dto.transaction;

import com.ecommerce.payment.enums.PaymentTransactionStatus;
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
public class PaymentTransactionUpdateDto {

//    Best practice: Do not allow clients to modify paymentId, transactionReference, or transactionType
//    after a transaction has been recorded.

    @NotBlank(message = "Transaction status is required")
    @Size(max = 50, message = "Transaction status cannot exceed 50 characters")
    private PaymentTransactionStatus status;
}