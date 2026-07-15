package com.steel.material.controller;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.base.Result;
import com.steel.material.dto.request.RawMaterialRequest;
import com.steel.material.dto.response.RawMaterialResponse;
import com.steel.material.service.RawMaterialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 原料管理 - REST API
 *
 * @author steel
 */
@RestController
@RequestMapping("/raw-materials")
@RequiredArgsConstructor
public class RawMaterialController {

    private final RawMaterialService rawMaterialService;

    @GetMapping("/{id}")
    public Result<RawMaterialResponse> getById(@PathVariable Long id) {
        return Result.success(rawMaterialService.findById(id));
    }

    @GetMapping
    public Result<PageResponse<RawMaterialResponse>> list(RawMaterialRequest request) {
        return Result.success(rawMaterialService.findByPage(request));
    }

    @GetMapping("/type/{type}")
    public Result<List<RawMaterialResponse>> listByType(@PathVariable String type) {
        return Result.success(rawMaterialService.findByType(type));
    }

    @PostMapping
    public Result<RawMaterialResponse> create(@Valid @RequestBody RawMaterialRequest request) {
        return Result.success("创建成功", rawMaterialService.create(request));
    }

    @PutMapping
    public Result<RawMaterialResponse> update(@Valid @RequestBody RawMaterialRequest request) {
        return Result.success("更新成功", rawMaterialService.update(request));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        rawMaterialService.deleteById(id);
        return Result.success("删除成功", null);
    }
}