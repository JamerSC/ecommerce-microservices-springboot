package com.ecommerce.order.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemResponseDto {
    private String id;

    private Long productId;

    private String productName;

    private String sku;

    private Double unitPrice;

    private Integer quantity;

    private Double lineTotal;
}
