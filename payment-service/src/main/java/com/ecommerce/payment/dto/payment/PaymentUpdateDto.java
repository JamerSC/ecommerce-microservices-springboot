package com.ecommerce.payment.dto.payment;

import com.ecommerce.payment.enums.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentUpdateDto {

//    Payment status should normally be updated by your payment-provider callback/webhook or verified provider API response,
//    not by an unrestricted client request. Restrict this DTO to trusted internal operations.

    @NotNull(message = "Payment status is required")
    private PaymentStatus status;

    private String paymentReference;
}
