package com.ecommerce.purchase.dto.purchase;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseApprovalRequestDto {

    @Size(max = 500, message = "Approval remarks must not exceed 500 characters")
    private String remarks;
}
