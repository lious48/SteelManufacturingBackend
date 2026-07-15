package com.steel.material.service;

import com.steel.material.common.base.PageResponse;
import com.steel.material.dto.request.CustomerRequest;
import com.steel.material.dto.response.CustomerResponse;

import java.util.List;

/**
 * 客户业务接口
 *
 * @author steel
 */
public interface CustomerService {

    /** 根据 ID 查询 */
    CustomerResponse findById(Long id);

    /** 分页查询（含关键字搜索） */
    PageResponse<CustomerResponse> findByPage(CustomerRequest request);

    /** 按行业查询 */
    List<CustomerResponse> findByIndustry(String industry);

    /** 创建 */
    CustomerResponse create(CustomerRequest request);

    /** 更新 */
    CustomerResponse update(CustomerRequest request);

    /** 逻辑删除 */
    void deleteById(Long id);
}