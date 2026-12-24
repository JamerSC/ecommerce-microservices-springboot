package com.ecommerce.cart.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartCreateDto {

    // No customerId.
    // Customer ID comes from authenticated JWT identity.
}
