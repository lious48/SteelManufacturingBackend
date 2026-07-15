package com.steel.material.repository;

import com.steel.material.entity.RawMaterial;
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
 * 原料数据访问层
 *
 * @author steel
 */
@Repository
public interface RawMaterialRepository extends JpaRepository<RawMaterial, Long>, JpaSpecificationExecutor<RawMaterial> {

    Optional<RawMaterial> findByCodeAndDeletedEquals(String code, Integer deleted);

    List<RawMaterial> findByTypeAndDeletedEquals(String type, Integer deleted);

    List<RawMaterial> findByNameContainingAndDeletedEquals(String name, Integer deleted);

    Page<RawMaterial> findByDeletedEquals(Integer deleted, Pageable pageable);

    @Query("SELECT r FROM RawMaterial r WHERE r.deleted = 0 AND (:keyword IS NULL OR :keyword = '' OR r.name LIKE %:keyword% OR r.code LIKE %:keyword%) AND (:type IS NULL OR :type = '' OR r.type = :type)")
    Page<RawMaterial> search(@Param("keyword") String keyword, @Param("type") String type, Pageable pageable);

    boolean existsByCodeAndDeletedEquals(String code, Integer deleted);
}
