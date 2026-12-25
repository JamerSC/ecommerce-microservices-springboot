package com.ecommerce.order.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequestDto {

    @NotBlank(message = "Product name is required")
    private String productId;

    private String productName;

    private String sku;

    private Double unitPrice;

    @NotNull(message = "Quantity is required")
    @Positive(message = "Quantity must be greater than zero")
    private Integer quantity;

//    @NotNull(message = "Product ID is required")
////    @Positive(message = "Product ID must be greater than zero")
//    private String productId;
//
//    @NotBlank(message = "Product name is required")
//    @Size(max = 255, message = "Product name must not exceed 255 characters")
//    private String productName;
//
//    @NotBlank(message = "SKU is required")
//    @Size(max = 100, message = "SKU must not exceed 100 characters")
//    private String sku;
//
//    @NotNull(message = "Unit price is required")
//    @DecimalMin(value = "0.01", message = "Unit price must be greater than zero")
//    @Digits(integer = 10, fraction = 2, message = "Unit price must have up to 10 integer digits and 2 decimal places")
//    private BigDecimal unitPrice;
//
//    @NotNull(message = "Quantity is required")
//    @Positive(message = "Quantity must be greater than zero")
//    private Integer quantity;
}
