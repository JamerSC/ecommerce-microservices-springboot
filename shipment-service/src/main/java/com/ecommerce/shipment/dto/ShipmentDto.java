package com.ecommerce.shipment.dto;

import com.ecommerce.shipment.enums.ShipmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentDto {

    private String id;
    private String orderId;
    private String trackingNumber;
    private ShipmentStatus status;

    private String createdBy;
    private OffsetDateTime createdAt;

    private String updatedBy;
    private OffsetDateTime updatedAt;
}