package com.ecommerce.inventory.repository;

import com.ecommerce.inventory.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface WarehouseRepository extends
        JpaRepository<Warehouse, String>,
        JpaSpecificationExecutor<Warehouse>
{
    //
}
