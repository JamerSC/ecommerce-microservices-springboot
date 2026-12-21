package com.ecommerce.product.dto.variant;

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
public class ProductVariantUpdateDto {

    @NotBlank(message = "SKU is required")
    @Size(max = 100)
    private String sku;

    @NotBlank(message = "Variant name is required")
    @Size(max = 150)
    private String variantName;

    @NotBlank(message = "Variant value is required")
    @Size(max = 150)
    private String variantValue;
}