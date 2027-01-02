package com.ecommerce.accounting.repository;

import com.ecommerce.accounting.entity.Accounting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AccountingRepository extends
        JpaRepository<Accounting, Long>,
        JpaSpecificationExecutor<Accounting>
{
    //
}
