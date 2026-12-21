package com.ecommerce.product.dto.image;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductImageUpdateDto {

    @NotBlank(message = "Image URL is required")
    @Size(max = 1000)
    private String imageUrl;

    @NotNull(message = "Primary image status is required")
    private Boolean isPrimary;
}
