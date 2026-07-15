package com.steel.material.service;

import com.steel.material.common.base.PageResponse;
import com.steel.material.dto.request.RawMaterialRequest;
import com.steel.material.dto.response.RawMaterialResponse;

import java.util.List;

/**
 * 原料业务接口
 *
 * @author steel
 */
public interface RawMaterialService {

    /** 根据 ID 查询 */
    RawMaterialResponse findById(Long id);

    /** 分页查询（含关键字搜索） */
    PageResponse<RawMaterialResponse> findByPage(RawMaterialRequest request);

    /** 按类型查询 */
    List<RawMaterialResponse> findByType(String type);

    /** 创建 */
    RawMaterialResponse create(RawMaterialRequest request);

    /** 更新 */
    RawMaterialResponse update(RawMaterialRequest request);

    /** 逻辑删除 */
    void deleteById(Long id);
}