package com.ecommerce.purchase.service;

import com.ecommerce.purchase.dto.PurchaseListDto;
import com.ecommerce.purchase.repository.PurchaseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class PurchaseServiceImpl implements PurchaseService {

    private final PurchaseRepository purchaseRepository;


    @Override
    public Page<PurchaseListDto> getInventoryList(String search, LocalDate dateFrom, LocalDate dateTo, Pageable pageable) {
        return null;
    }
}
