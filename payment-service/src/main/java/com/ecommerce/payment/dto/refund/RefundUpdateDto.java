package com.ecommerce.payment.dto.refund;

import com.ecommerce.payment.enums.RefundStatus;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RefundUpdateDto {

    @NotNull(message = "Refund status is required")
    private RefundStatus status;
}