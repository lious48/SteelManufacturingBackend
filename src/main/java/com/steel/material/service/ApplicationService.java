package com.steel.material.service;

import com.steel.material.common.base.PageResponse;
import com.steel.material.dto.request.ApplicationRequest;
import com.steel.material.dto.response.ApplicationResponse;

import java.util.List;

/**
 * 应用领域业务接口
 *
 * @author steel
 */
public interface ApplicationService {

    /** 根据 ID 查询 */
    ApplicationResponse findById(Long id);

    /** 分页查询（含关键字搜索） */
    PageResponse<ApplicationResponse> findByPage(ApplicationRequest request);

    /** 按类型查询 */
    List<ApplicationResponse> findByType(String type);

    /** 创建 */
    ApplicationResponse create(ApplicationRequest request);

    /** 更新 */
    ApplicationResponse update(ApplicationRequest request);

    /** 逻辑删除 */
    void deleteById(Long id);
}