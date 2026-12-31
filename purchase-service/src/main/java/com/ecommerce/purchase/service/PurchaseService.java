package com.ecommerce.purchase.service;

import com.ecommerce.purchase.dto.purchase.PurchaseListDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface PurchaseService {

    Page<PurchaseListDto> getPurchaseList(
            String search,
            LocalDate dateFrom,
            LocalDate dateTo,
            Pageable pageable
    );
}
