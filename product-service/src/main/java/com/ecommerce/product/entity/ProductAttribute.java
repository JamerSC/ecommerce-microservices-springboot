package com.ecommerce.product.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductAttribute {
    // id, product_id, attribute_name, attribute_value
    private Long id;
    private Long productId;
    private String attributeName;
    private String attributeValue;
}
