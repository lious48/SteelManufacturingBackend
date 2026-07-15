package com.steel.material.repository;

import com.steel.material.entity.Supplier;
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
 * 供应商数据访问层
 *
 * @author steel
 */
@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long>, JpaSpecificationExecutor<Supplier> {

    Optional<Supplier> findByCodeAndDeletedEquals(String code, Integer deleted);

    List<Supplier> findByTypeAndDeletedEquals(String type, Integer deleted);

    Page<Supplier> findByDeletedEquals(Integer deleted, Pageable pageable);

    @Query("SELECT s FROM Supplier s WHERE s.deleted = 0 AND (:keyword IS NULL OR :keyword = '' OR s.name LIKE %:keyword% OR s.code LIKE %:keyword%) AND (:type IS NULL OR :type = '' OR s.type = :type)")
    Page<Supplier> search(@Param("keyword") String keyword, @Param("type") String type, Pageable pageable);

    boolean existsByCodeAndDeletedEquals(String code, Integer deleted);

    Optional<Supplier> findByCreditCodeAndDeletedEquals(String creditCode, Integer deleted);

    boolean existsByCreditCodeAndDeletedEquals(String creditCode, Integer deleted);
}
