package com.ecommerce.purchase.controller;

import com.ecommerce.purchase.dto.purchase.PurchaseListDto;
import com.ecommerce.purchase.service.PurchaseService;
import com.ecommerce.purchase.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/ecommerce/purchases")
@RequiredArgsConstructor
public class PurchaseController {

    //
    private final PurchaseService purchaseService;

    @GetMapping("/")
    public ResponseEntity<ApiResponse<Page<PurchaseListDto>>> getAllPurchases(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        Page<PurchaseListDto> purchaseList = purchaseService.getInventoryList(search, dateFrom, dateTo, pageable);
        return ResponseEntity.ok(ApiResponse.<Page<PurchaseListDto>>builder()
                .success(true)
                .message("Purchases retrieved successfully.")
                .data(purchaseList)
                .status(200)
                .timestamp(OffsetDateTime.now())
                .build());
    }
}
