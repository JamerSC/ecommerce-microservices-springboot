package com.ecommerce.shipment.dto;

import com.ecommerce.shipment.enums.ShipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentUpdateDto {

//    The orderId is intentionally excluded from the update DTO because a shipment should
//    remain associated with its original order.

    @NotBlank(message = "Tracking number is required")
    @Size(max = 100, message = "Tracking number must not exceed 100 characters")
    private String trackingNumber;

    @NotNull(message = "Shipment status is required")
    private ShipmentStatus status;
}