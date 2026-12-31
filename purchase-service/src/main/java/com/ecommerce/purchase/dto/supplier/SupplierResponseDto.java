package com.ecommerce.purchase.dto.supplier;

import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierResponseDto {

    private String id;

    private String supplierName;
    private String supplierCode;
    private String contactPerson;
    private String email;
    private String phone;

    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;

    private String paymentTerms;
    private Boolean active;

    private Long createdBy;
    private OffsetDateTime createdAt;

    private Long updatedBy;
    private OffsetDateTime updatedAt;
}
