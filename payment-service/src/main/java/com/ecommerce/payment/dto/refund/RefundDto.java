package com.ecommerce.payment.dto.refund;

import com.ecommerce.payment.enums.RefundStatus;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RefundDto {

    private String id;
    private String paymentId;
    private BigDecimal totalAmount;
    private String reason;
    private RefundStatus status;
}
