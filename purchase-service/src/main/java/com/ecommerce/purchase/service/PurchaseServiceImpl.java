package com.ecommerce.purchase.service;

import com.ecommerce.purchase.dto.purchase.PurchaseListDto;
import com.ecommerce.purchase.entity.Purchase;
import com.ecommerce.purchase.repository.PurchaseRepository;
import com.ecommerce.purchase.repository.PurchaseSpecification;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class PurchaseServiceImpl implements PurchaseService {

    private final PurchaseRepository purchaseRepository;


    @Override
    public Page<PurchaseListDto> getPurchaseList(
            String search,
            LocalDate dateFrom,
            LocalDate dateTo,
            Pageable pageable)
    {
        log.debug("Fetching users with search: {}, dateFrom: {}, dateTo: {}, pageable: {}",
                search, dateFrom, dateTo, pageable);

        Specification<Purchase> spec = Specification.allOf(
                PurchaseSpecification.search(search),
                PurchaseSpecification.dateBetween(dateFrom, dateTo)
        );

        return purchaseRepository.findAll(spec, pageable)
                .map(purchase -> new PurchaseListDto(
                        purchase.getId(),
                        purchase.getPurchaseNumber(),
                        purchase.getSupplier().getId(),
                        purchase.getSupplier().getSupplierName(),
                        purchase.getPurchaseDate(),
                        purchase.getExpectedDeliveryDate(),
                        purchase.getStatus(),
                        purchase.getSubtotal(),
                        purchase.getDiscount(),
                        purchase.getTaxAmount(),
                        purchase.getShippingFee(),
                        purchase.getCurrency(),
                        purchase.getItems(),
                        purchase.getNotes(),
                        purchase.getApprovedBy(),
                        purchase.getApprovedAt(),
                        purchase.getCreatedBy(),
                        purchase.getCreatedAt(),
                        purchase.getUpdatedBy(),
                        purchase.getUpdatedAt()
                ));
    }
}
