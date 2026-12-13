package com.ecommerce.product.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Category {
    // 	id, name, description, parent_id
    private Long id;
    private String name;
    private String description;
    private Long parentId;
}
