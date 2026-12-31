package com.ecommerce.purchase.dto.purchase;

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
public class PurchaseRequestDto {

    @NotBlank(message = "Purchase number is required")
    @Size(max = 50, message = "Purchase number must not exceed 50 characters")
    private String purchaseNumber;

    @NotBlank(message = "Supplier ID is required")
    private String supplierId;

    @NotNull(message = "Purchase date is required")
    private OffsetDateTime purchaseDate;

    private OffsetDateTime expectedDeliveryDate;

    private PurchaseStatus status;

    @DecimalMin(value = "0.00", message = "Discount cannot be negative")
    @Digits(integer = 13, fraction = 2)
    private BigDecimal discount;

    @DecimalMin(value = "0.00", message = "Tax amount cannot be negative")
    @Digits(integer = 13, fraction = 2)
    private BigDecimal taxAmount;

    @DecimalMin(value = "0.00", message = "Shipping fee cannot be negative")
    @Digits(integer = 13, fraction = 2)
    private BigDecimal shippingFee;

    @Pattern(
            regexp = "^[A-Z]{3}$",
            message = "Currency must be a valid 3-letter uppercase code"
    )
    private String currency;

    @NotEmpty(message = "Purchase must contain at least one item")
    @Valid
    private List<PurchaseItemRequestDto> items;

    @Size(max = 500, message = "Notes must not exceed 500 characters")
    private String notes;
}
