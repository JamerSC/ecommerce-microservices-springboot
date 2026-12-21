package com.ecommerce.inventory.dto.warehouse;

import com.ecommerce.inventory.enums.WarehouseStatus;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseUpdateDto {

    @NotBlank(message = "Warehouse name is required")
    @Size(max = 150, message = "Warehouse name cannot exceed 150 characters")
    private String name;

    @NotBlank(message = "Warehouse address is required")
    @Size(max = 500, message = "Warehouse address cannot exceed 500 characters")
    private String address;

    @NotNull(message = "Warehouse status is required")
    private WarehouseStatus status;
}
