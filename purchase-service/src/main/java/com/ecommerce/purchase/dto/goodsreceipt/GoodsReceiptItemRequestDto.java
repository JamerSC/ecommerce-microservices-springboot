package com.ecommerce.purchase.dto.goodsreceipt;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class GoodsReceiptItemRequestDto {

    @NotNull(message = "Product ID is required")
    @Positive(message = "Product ID must be greater than zero")
    private Long productId;

    @NotBlank(message = "SKU is required")
    @Size(max = 100, message = "SKU must not exceed 100 characters")
    private String sku;

    @NotNull(message = "Expected quantity is required")
    @Positive(message = "Expected quantity must be greater than zero")
    private Integer quantityExpected;

    @NotNull(message = "Received quantity is required")
    @PositiveOrZero(message = "Received quantity cannot be negative")
    private Integer quantityReceived;

    @NotNull(message = "Rejected quantity is required")
    @PositiveOrZero(message = "Rejected quantity cannot be negative")
    private Integer quantityRejected;

    @Size(max = 500, message = "Remarks must not exceed 500 characters")
    private String remarks;
}
