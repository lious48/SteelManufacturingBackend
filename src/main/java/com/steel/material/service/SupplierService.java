package com.steel.material.service;

import com.steel.material.common.base.PageResponse;
import com.steel.material.dto.request.SupplierRequest;
import com.steel.material.dto.response.SupplierResponse;

import java.util.List;

/**
 * 供应商业务接口
 *
 * @author steel
 */
public interface SupplierService {

    /** 根据 ID 查询 */
    SupplierResponse findById(Long id);

    /** 分页查询（含关键字搜索） */
    PageResponse<SupplierResponse> findByPage(SupplierRequest request);

    /** 按类型查询 */
    List<SupplierResponse> findByType(String type);

    /** 创建 */
    SupplierResponse create(SupplierRequest request);

    /** 更新 */
    SupplierResponse update(SupplierRequest request);

    /** 逻辑删除 */
    void deleteById(Long id);
}