package com.ecommerce.purchase.dto.goodsreceipt;

import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoodsReceiptResponseDto {

    private String id;

    private String receiptNumber;

    private String purchaseId;

    private String purchaseNumber;

    private OffsetDateTime receivedDate;

    private String receivedBy;

    private String notes;

    private List<GoodsReceiptItemResponseDto> items;

    private Long createdBy;

    private OffsetDateTime createdAt;

    private Long updatedBy;

    private OffsetDateTime updatedAt;
}
