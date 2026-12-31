package com.ecommerce.purchase.service;

import com.ecommerce.purchase.dto.PurchaseListDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface PurchaseService {

    Page<PurchaseListDto> getInventoryList(
            String search,
            LocalDate dateFrom,
            LocalDate dateTo,
            Pageable pageable
    );
}
