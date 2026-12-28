package com.ecommerce.inventory.service;

import com.ecommerce.inventory.dto.inventory.InventoryDto;
import com.ecommerce.inventory.dto.inventory.InventoryListDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;

public interface InventoryService {

    Page<InventoryListDto> getInventoryList(
            String search,
            LocalDate dateFrom,
            LocalDate dateTo,
            Pageable pageable
    );

    InventoryDto getProductStock(String inventoryId);

    InventoryDto createProductStock(
            InventoryDto inventoryDto,
            Authentication authentication
    );

    InventoryDto updateProductStock(
            String inventoryId,
            InventoryDto inventoryDto,
            Authentication authentication
    );

    void deleteProductStock(
            Long inventoryId,
            Authentication authentication
    );

    String getTestInventory();
}
