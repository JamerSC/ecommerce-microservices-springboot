package com.ecommerce.shipment.dto;

import lombok.*;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentTrackingEventDto {

    private String id;
    private String shipmentId;
    private String status;
    private String location;
    private OffsetDateTime eventTime;
}
