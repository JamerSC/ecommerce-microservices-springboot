package com.ecommerce.purchase.repository;

import com.ecommerce.purchase.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PurchaseRepository extends
        JpaRepository<Purchase, Long>,
        JpaSpecificationExecutor<Purchase>
{
    //
}
