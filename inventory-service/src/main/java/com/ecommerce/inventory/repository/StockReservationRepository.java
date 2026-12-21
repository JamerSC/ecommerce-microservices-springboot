package com.ecommerce.inventory.repository;

import com.ecommerce.inventory.entity.StockReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StockReservationRepository extends
        JpaRepository<StockReservation, Long>,
        JpaSpecificationExecutor<StockReservation>
{
    //
}
