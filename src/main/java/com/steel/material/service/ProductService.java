package com.steel.material.service;

import com.steel.material.common.base.PageResponse;
import com.steel.material.dto.request.ProductRequest;
import com.steel.material.dto.response.ProductResponse;

import java.util.List;

/**
 * 产品业务接口
 *
 * @author steel
 */
public interface ProductService {

    /** 根据 ID 查询 */
    ProductResponse findById(Long id);

    /** 分页查询（含关键字搜索） */
    PageResponse<ProductResponse> findByPage(ProductRequest request);

    /** 按分类查询 */
    List<ProductResponse> findByCategory(String category);

    /** 创建 */
    ProductResponse create(ProductRequest request);

    /** 更新 */
    ProductResponse update(ProductRequest request);

    /** 逻辑删除 */
    void deleteById(Long id);
}