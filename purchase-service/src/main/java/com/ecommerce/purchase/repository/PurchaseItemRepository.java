package com.ecommerce.purchase.repository;

import com.ecommerce.purchase.entity.PurchaseItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PurchaseItemRepository extends
        JpaRepository<PurchaseItem, Long>,
        JpaSpecificationExecutor<PurchaseItem>
{
    //
}
