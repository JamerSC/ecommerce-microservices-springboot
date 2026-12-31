package com.ecommerce.purchase.repository;

import com.ecommerce.purchase.entity.GoodsReceipt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GoodsReceiptRepository extends
        JpaRepository<GoodsReceipt, Long>,
        JpaSpecificationExecutor<GoodsReceipt>
{
    //
}
