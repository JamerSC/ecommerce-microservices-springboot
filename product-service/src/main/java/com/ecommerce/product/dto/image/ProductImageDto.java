package com.ecommerce.product.dto.image;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductImageDto {

    private String id;
    private String productId;
    private String imageUrl;
    private Boolean isPrimary;
}
