package com.ecommerce.inventory.dto.movement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockMovementDto {

    private String id;

    private String productId;

    private String movementType;

    private Integer quantity;

    private String referenceId;

    private OffsetDateTime createdAt;
}