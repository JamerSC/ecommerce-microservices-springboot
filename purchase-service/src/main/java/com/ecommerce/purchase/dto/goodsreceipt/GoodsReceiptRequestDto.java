package com.ecommerce.purchase.dto.goodsreceipt;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoodsReceiptRequestDto {


    @NotBlank(message = "Receipt number is required")
    @Size(max = 50, message = "Receipt number must not exceed 50 characters")
    private String receiptNumber;

    @NotBlank(message = "Purchase ID is required")
    private String purchaseId;

    @NotNull(message = "Received date is required")
    private OffsetDateTime receivedDate;

    @Size(max = 150, message = "Received by must not exceed 150 characters")
    private String receivedBy;

    @Size(max = 500, message = "Notes must not exceed 500 characters")
    private String notes;

    @NotEmpty(message = "Goods receipt must contain at least one item")
    @Valid
    private List<GoodsReceiptItemRequestDto> items;
}
