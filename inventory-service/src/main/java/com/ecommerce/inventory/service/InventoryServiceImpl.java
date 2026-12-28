package com.ecommerce.inventory.service;

import com.ecommerce.inventory.dto.inventory.InventoryDto;
import com.ecommerce.inventory.dto.inventory.InventoryListDto;
import com.ecommerce.inventory.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    @Override
    public Page<InventoryListDto> getInventoryList(
            String search,
            LocalDate dateFrom,
            LocalDate dateTo,
            Pageable pageable
    ) {
        return null;
    }

    @Override
    public InventoryDto getProductStock(String inventoryId) {
        return null;
    }

    @Override
    public InventoryDto createProductStock(
            InventoryDto inventoryDto,
            Authentication authentication
    ) {
        return null;
    }

    @Override
    public InventoryDto updateProductStock(
            String inventoryId,
            InventoryDto inventoryDto,
            Authentication authentication
    ) {
        return null;
    }

    @Override
    public void deleteProductStock(
            Long inventoryId,
            Authentication authentication
    ) {

    }


    @Override
    public String getTestInventory() {
        return "Test Inventory Service";
    }
}
