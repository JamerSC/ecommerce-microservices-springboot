package com.ecommerce.purchase.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseItemResponseDto {

    private String id;

    private Long productId;

    private String sku;

    private String productName;

    private Integer quantity;

    private Integer quantityReceived;

    private Integer quantityRemaining;

    private BigDecimal unitCost;

    private BigDecimal subtotal;

    private BigDecimal taxAmount;

    private BigDecimal totalAmount;
}
