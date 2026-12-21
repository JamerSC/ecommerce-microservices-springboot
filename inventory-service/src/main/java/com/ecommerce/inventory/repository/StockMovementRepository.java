package com.ecommerce.inventory.repository;

import com.ecommerce.inventory.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StockMovementRepository extends
        JpaRepository<StockMovement, Long>,
        JpaSpecificationExecutor<StockMovement>
{
    //
}
