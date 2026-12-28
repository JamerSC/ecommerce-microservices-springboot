package com.ecommerce.inventory.controller;

import com.ecommerce.inventory.dto.inventory.InventoryDto;
import com.ecommerce.inventory.dto.inventory.InventoryListDto;
import com.ecommerce.inventory.dto.reservation.StockReservationDto;
import com.ecommerce.inventory.entity.Inventory;
import com.ecommerce.inventory.service.InventoryService;
import com.ecommerce.inventory.util.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/ecommerce/inventory")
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

    @GetMapping("/")
    public ResponseEntity<ApiResponse<Page<InventoryListDto>>> getAllInventoryList(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        Page<InventoryListDto> inventoryList = inventoryService.getInventoryList(search, dateFrom, dateTo, pageable);
        return ResponseEntity.ok(ApiResponse.<Page<InventoryListDto>>builder()
                .success(true)
                .message("Inventory List retrieved successfully.")
                .data(inventoryList)
                .status(200)
                .timestamp(OffsetDateTime.now())
                .build());
    }


    @GetMapping("/products/{productId}")
    public ResponseEntity<List<InventoryDto>> getProductStock(
            @PathVariable
            @NotBlank(message = "Product ID is required")
            String productId) {

        return null;

//        return ResponseEntity.ok(
//                inventoryService.getProductStock(productId)
//        );
    }

    @PostMapping("/reservations")
    public ResponseEntity<StockReservationDto> reserveStock(
            @Valid @RequestBody
            StockReservationDto requestDTO) {

        return null;

//        return ResponseEntity
//                .status(HttpStatus.CREATED)
//                .body(inventoryService.reserveStock(requestDTO));
    }



//    @GetMapping("/test")
//    public String testInventory() {
//        return inventoryService.getTestInventory();
//    }
}
