package com.ecommerce.product.repository;

import com.ecommerce.product.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface CategoryRepository extends
        JpaRepository<Category, Long>,
        JpaSpecificationExecutor<Category>
{
    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndParentId(
            String name,
            Long parentId
    );

    List<Category> findByParentId(Long parentId);

    List<Category> findByParentIdIsNull();

    boolean existsByParentId(Long parentId);
}
