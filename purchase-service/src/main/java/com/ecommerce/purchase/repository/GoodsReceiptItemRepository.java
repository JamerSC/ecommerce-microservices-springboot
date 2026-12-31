package com.ecommerce.purchase.repository;

import com.ecommerce.purchase.entity.GoodsReceiptItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GoodsReceiptItemRepository extends
        JpaRepository<GoodsReceiptItem, Long>,
        JpaSpecificationExecutor<GoodsReceiptItem>
{
    //
}
