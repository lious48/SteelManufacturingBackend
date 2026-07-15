package com.steel.material.repository;

import com.steel.material.entity.Customer;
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
 * 客户数据访问层
 *
 * @author steel
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>, JpaSpecificationExecutor<Customer> {

    Optional<Customer> findByCodeAndDeletedEquals(String code, Integer deleted);

    List<Customer> findByIndustryAndDeletedEquals(String industry, Integer deleted);

    Page<Customer> findByDeletedEquals(Integer deleted, Pageable pageable);

    @Query("SELECT c FROM Customer c WHERE c.deleted = 0 AND (:keyword IS NULL OR :keyword = '' OR c.name LIKE %:keyword% OR c.code LIKE %:keyword%) AND (:industry IS NULL OR :industry = '' OR c.industry = :industry)")
    Page<Customer> search(@Param("keyword") String keyword, @Param("industry") String industry, Pageable pageable);

    boolean existsByCodeAndDeletedEquals(String code, Integer deleted);

    Optional<Customer> findByCreditCodeAndDeletedEquals(String creditCode, Integer deleted);

    boolean existsByCreditCodeAndDeletedEquals(String creditCode, Integer deleted);
}
