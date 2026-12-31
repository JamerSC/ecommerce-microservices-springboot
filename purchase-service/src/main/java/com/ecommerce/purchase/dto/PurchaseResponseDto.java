package com.ecommerce.purchase.dto;

import com.ecommerce.purchase.enums.PurchaseStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseResponseDto {

    private String id;

    private String purchaseNumber;

    private String supplierId;

    private String supplierName;

    private OffsetDateTime purchaseDate;

    private OffsetDateTime expectedDeliveryDate;

    private PurchaseStatus status;

    private BigDecimal subtotal;

    private BigDecimal discount;

    private BigDecimal taxAmount;

    private BigDecimal shippingFee;

    private BigDecimal totalAmount;

    private String currency;

    private List<PurchaseItemResponseDto> items;

    private String notes;

    private String approvedBy;

    private OffsetDateTime approvedAt;

    private Long createdBy;

    private OffsetDateTime createdAt;

    private Long updatedBy;

    private OffsetDateTime updatedAt;
}
