package com.ecommerce.product.dto.attribute;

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
public class ProductAttributeCreateDto {

    @NotBlank(message = "Product ID is required")
    private String productId;

    @NotBlank(message = "Attribute name is required")
    @Size(max = 150)
    private String attributeName;

    @NotBlank(message = "Attribute value is required")
    @Size(max = 150)
    private String attributeValue;
}
