package com.ecommerce.inventory.controller;

import com.ecommerce.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ecommerce/inventories")
@RequiredArgsConstructor
public class InventoryController {

//    Method	Endpoint	                                Purpose
//    GET	    /api/inventory/products/{productId}	        Get stock
//    GET	    /api/inventory	                            List inventory
//    POST	    /api/inventory/reservations	                Reserve stock
//    POST	    /api/inventory/reservations/{id}/confirm	Confirm reservation
//    POST	    /api/inventory/reservations/{id}/release	Release reservation
//    PATCH	    /api/inventory/products/{productId}/adjust	Adjust stock

    private final InventoryService inventoryService;

    @GetMapping("/test")
    public String testInventory() {
        return inventoryService.getTestInventory();
    }
}
