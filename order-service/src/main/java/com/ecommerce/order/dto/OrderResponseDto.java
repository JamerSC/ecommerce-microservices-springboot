package com.ecommerce.order.dto;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderResponseDto {
    private Long productId;
    private Integer quantity;
    private BigDecimal productAmount;
    private BigDecimal totalAmount;
}
