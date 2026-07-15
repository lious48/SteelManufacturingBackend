package com.steel.material.repository;

import com.steel.material.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 产品数据访问层
 *
 * @author steel
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    Optional<Product> findByCodeAndDeletedEquals(String code, Integer deleted);

    List<Product> findByCategoryAndDeletedEquals(String category, Integer deleted);

    Page<Product> findByDeletedEquals(Integer deleted, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.deleted = 0 AND (:keyword IS NULL OR :keyword = '' OR p.name LIKE %:keyword% OR p.code LIKE %:keyword% OR p.grade LIKE %:keyword%) AND (:category IS NULL OR :category = '' OR p.category = :category)")
    Page<Product> search(@Param("keyword") String keyword, @Param("category") String category, Pageable pageable);

    boolean existsByCodeAndDeletedEquals(String code, Integer deleted);
}
