package com.ecommerce.inventory.dto.reservation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockReservationDto {

    private String id;

    private String orderId;

    private String productId;

    private Integer quantity;

    private String status;

    private OffsetDateTime expiresAt;

    private String createdBy;

    private OffsetDateTime createdAt;

    private String updatedBy;

    private OffsetDateTime updatedAt;
}
