package com.steel.material.controller;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.base.Result;
import com.steel.material.dto.request.ApplicationRequest;
import com.steel.material.dto.response.ApplicationResponse;
import com.steel.material.service.ApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 应用领域管理 - REST API
 *
 * @author steel
 */
@RestController
@RequestMapping("/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @GetMapping("/{id}")
    public Result<ApplicationResponse> getById(@PathVariable Long id) {
        return Result.success(applicationService.findById(id));
    }

    @GetMapping
    public Result<PageResponse<ApplicationResponse>> list(ApplicationRequest request) {
        return Result.success(applicationService.findByPage(request));
    }

    @GetMapping("/type/{type}")
    public Result<List<ApplicationResponse>> listByType(@PathVariable String type) {
        return Result.success(applicationService.findByType(type));
    }

    @PostMapping
    public Result<ApplicationResponse> create(@Valid @RequestBody ApplicationRequest request) {
        return Result.success("创建成功", applicationService.create(request));
    }

    @PutMapping
    public Result<ApplicationResponse> update(@Valid @RequestBody ApplicationRequest request) {
        return Result.success("更新成功", applicationService.update(request));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        applicationService.deleteById(id);
        return Result.success("删除成功", null);
    }
}