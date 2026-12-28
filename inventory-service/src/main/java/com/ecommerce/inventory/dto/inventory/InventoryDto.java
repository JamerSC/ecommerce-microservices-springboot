package com.ecommerce.inventory.dto.inventory;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDto {

    private String id;
    private String productId;
    private String warehouseId;

    private Integer quantityOnHand;
    private Integer quantityReserved;

    // Calculated field
    private Integer availableQuantity;

    private Long createdBy;

    private OffsetDateTime createdAt;

    private Long updatedBy;

    private OffsetDateTime updatedAt;
}