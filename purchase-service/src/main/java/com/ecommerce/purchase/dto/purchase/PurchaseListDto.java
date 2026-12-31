package com.ecommerce.purchase.dto.purchase;

import com.ecommerce.purchase.entity.PurchaseItem;
import com.ecommerce.purchase.enums.PurchaseStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseListDto {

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

    public PurchaseListDto(
            Long id,
            String purchaseNumber,
            Long id1,
            String supplierName,
            OffsetDateTime purchaseDate,
            OffsetDateTime expectedDeliveryDate,
            PurchaseStatus status,
            BigDecimal subtotal,
            BigDecimal discount,
            BigDecimal taxAmount,
            BigDecimal shippingFee,
            String currency,
            List<PurchaseItem> items,
            String notes,
            String approvedBy,
            OffsetDateTime approvedAt,
            Long createdBy,
            OffsetDateTime createdAt,
            Long updatedBy,
            OffsetDateTime updatedAt
    ) {
        //
    }
}
