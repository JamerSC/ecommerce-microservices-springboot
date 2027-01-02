package com.ecommerce.shipment.repository;

import com.ecommerce.shipment.entity.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ShipmentRepository extends
        JpaRepository<Shipment, Long>,
        JpaSpecificationExecutor<Shipment>
{
    //
}
