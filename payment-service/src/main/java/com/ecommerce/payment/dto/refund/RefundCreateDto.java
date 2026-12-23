package com.ecommerce.payment.dto.refund;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RefundCreateDto {

    @NotBlank(message = "Payment ID is required")
    private String paymentId;

    @NotNull(message = "Refund amount is required")
    @DecimalMin(
            value = "0.01",
            message = "Refund amount must be greater than zero"
    )
    @Digits(
            integer = 10,
            fraction = 2,
            message = "Refund amount must have up to 10 integer digits and 2 decimal places"
    )
    private BigDecimal totalAmount;

    @NotBlank(message = "Refund reason is required")
    @Size(max = 1000, message = "Refund reason cannot exceed 1000 characters")
    private String reason;
}
