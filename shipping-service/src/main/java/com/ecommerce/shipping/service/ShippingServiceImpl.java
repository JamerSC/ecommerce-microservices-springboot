package com.ecommerce.shipping.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class ShippingServiceImpl implements ShippingService {

    @Override
    public String testShippingService() {
        return "Test Shipping Service";
    }
}
