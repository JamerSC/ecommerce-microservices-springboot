package com.ecommerce.cart.dto;

import com.ecommerce.cart.enums.CartStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartDto {

    private String id;
    private String customerId;
    private CartStatus cartStatus;

    private List<CartItemDto> items;

    private String createdBy;
    private OffsetDateTime createdAt;

    private String updatedBy;
    private OffsetDateTime updatedAt;
}