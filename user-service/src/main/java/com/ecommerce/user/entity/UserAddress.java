package com.ecommerce.user.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserAddress {
    // id, user_id, address_line, city, state, postal_code, country, is_default

    private Long id;
    private Long userId;
    private String addressLine;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private Boolean isDefault;
}
