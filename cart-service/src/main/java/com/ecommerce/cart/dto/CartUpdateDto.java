package com.ecommerce.cart.dto;

import com.ecommerce.cart.enums.CartStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartUpdateDto {

    @NotNull(message = "Cart status is required")
    private CartStatus cartStatus;
}
