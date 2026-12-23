package com.ecommerce.payment.dto.payment;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentCreateDto {

//    Important security correction: Do not accept or store card numbers and CCV/CVV in your Payment entity or DTOs.
//    Use a payment provider such as Stripe or PayPal and store only provider references and safe payment-method details.

    @NotBlank(message = "Order ID is required")
    private String orderId;

    @NotBlank(message = "Customer ID is required")
    private String customerId;

    @NotNull(message = "Total amount is required")
    @DecimalMin(
            value = "0.01",
            message = "Total amount must be greater than zero"
    )
    @Digits(
            integer = 10,
            fraction = 2,
            message = "Total amount must have up to 10 integer digits and 2 decimal places"
    )
    private BigDecimal totalAmount;

    @NotBlank(message = "Currency is required")
    @Pattern(
            regexp = "^[A-Z]{3}$",
            message = "Currency must be a valid three-letter uppercase code"
    )
    private String currency;

    @NotBlank(message = "Payment provider is required")
    @Size(max = 30)
    private String provider;

    // Token or payment method reference from the provider.
    @NotBlank(message = "Payment method reference is required")
    private String paymentMethodReference;
}
