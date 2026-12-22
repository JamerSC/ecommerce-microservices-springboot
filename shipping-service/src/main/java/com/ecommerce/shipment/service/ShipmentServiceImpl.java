package com.ecommerce.shipment.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class ShipmentServiceImpl implements ShipmentService {

    @Override
    public String testShippingService() {
        return "Test Shipping Service";
    }
}
