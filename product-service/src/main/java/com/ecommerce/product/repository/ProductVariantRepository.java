package com.ecommerce.product.repository;

import com.ecommerce.product.entity.ProductAttribute;
import com.ecommerce.product.entity.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProductVariantRepository extends
        JpaRepository<ProductVariant, String>,
        JpaSpecificationExecutor<ProductVariant>
{
    //
}