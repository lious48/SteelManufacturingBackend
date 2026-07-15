package com.steel.material.repository;

import com.steel.material.entity.Application;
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
 * 应用领域数据访问层
 *
 * @author steel
 */
@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long>, JpaSpecificationExecutor<Application> {

    Optional<Application> findByCodeAndDeletedEquals(String code, Integer deleted);

    List<Application> findByTypeAndDeletedEquals(String type, Integer deleted);

    Page<Application> findByDeletedEquals(Integer deleted, Pageable pageable);

    @Query("SELECT a FROM Application a WHERE a.deleted = 0 AND (:keyword IS NULL OR :keyword = '' OR a.name LIKE %:keyword% OR a.code LIKE %:keyword%) AND (:type IS NULL OR :type = '' OR a.type = :type)")
    Page<Application> search(@Param("keyword") String keyword, @Param("type") String type, Pageable pageable);

    boolean existsByCodeAndDeletedEquals(String code, Integer deleted);
}
