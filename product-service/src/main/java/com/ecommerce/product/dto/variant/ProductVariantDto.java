package com.ecommerce.product.dto.variant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductVariantDto {

    private String id;
    private String productId;
    private String sku;
    private String variantName;
    private String variantValue;
}