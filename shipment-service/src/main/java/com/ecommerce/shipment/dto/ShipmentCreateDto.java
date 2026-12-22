package com.ecommerce.shipment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentCreateDto {

    // assigning the initial shipment status in your service layer rather than accepting it from the client.
    // assumes PENDING exists in your ShipmentStatus enum.

    @NotBlank(message = "Order ID is required")
    private String orderId;

    @NotBlank(message = "Tracking number is required")
    @Size(max = 100, message = "Tracking number must not exceed 100 characters")
    private String trackingNumber;
}