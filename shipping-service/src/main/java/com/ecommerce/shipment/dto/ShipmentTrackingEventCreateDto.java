package com.ecommerce.shipment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentTrackingEventCreateDto {

    @NotBlank(message = "Shipment ID is required")
    private String shipmentId;

    @NotBlank(message = "Status is required")
    @Size(max = 100, message = "Status must not exceed 100 characters")
    private String status;

    @NotBlank(message = "Location is required")
    @Size(max = 255, message = "Location must not exceed 255 characters")
    private String location;

    @NotNull(message = "Event time is required")
    private OffsetDateTime eventTime;
}
