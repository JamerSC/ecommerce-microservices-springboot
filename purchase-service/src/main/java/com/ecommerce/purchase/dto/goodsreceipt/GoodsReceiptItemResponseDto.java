package com.ecommerce.purchase.dto.goodsreceipt;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoodsReceiptItemResponseDto {

    private String id;

    private Long productId;

    private String sku;

    private Integer quantityExpected;

    private Integer quantityReceived;

    private Integer quantityRejected;

    // Calculated fields
    private Integer quantityAccepted;

    private Integer quantityOutstanding;

    private String remarks;
}
