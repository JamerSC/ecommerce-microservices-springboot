package com.ecommerce.cart.dto;

import lombok.*;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDto {

    private String id;
    private String cartId;
    private String productId;

    private Integer quantity;

    private OffsetDateTime addedAt;
}