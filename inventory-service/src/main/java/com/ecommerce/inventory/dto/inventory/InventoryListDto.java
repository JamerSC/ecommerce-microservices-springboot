package com.ecommerce.inventory.dto.inventory;

import lombok.*;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryListDto {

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
