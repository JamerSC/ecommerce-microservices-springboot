package com.ecommerce.purchase.repository;

import com.ecommerce.purchase.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SupplierRepository extends
        JpaRepository<Supplier, Long>,
        JpaSpecificationExecutor<Supplier>
{
    //
}
