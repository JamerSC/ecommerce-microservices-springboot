package com.ecommerce.inventory.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    @Override
    public String getTestInventory() {
        return "Test Inventory Service";
    }
}
