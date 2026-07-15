package com.steel.material.controller;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.base.Result;
import com.steel.material.dto.request.SupplierRequest;
import com.steel.material.dto.response.SupplierResponse;
import com.steel.material.service.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 供应商管理 - REST API
 *
 * @author steel
 */
@RestController
@RequestMapping("/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;

    @GetMapping("/{id}")
    public Result<SupplierResponse> getById(@PathVariable Long id) {
        return Result.success(supplierService.findById(id));
    }

    @GetMapping
    public Result<PageResponse<SupplierResponse>> list(SupplierRequest request) {
        return Result.success(supplierService.findByPage(request));
    }

    @GetMapping("/type/{type}")
    public Result<List<SupplierResponse>> listByType(@PathVariable String type) {
        return Result.success(supplierService.findByType(type));
    }

    @PostMapping
    public Result<SupplierResponse> create(@Valid @RequestBody SupplierRequest request) {
        return Result.success("创建成功", supplierService.create(request));
    }

    @PutMapping
    public Result<SupplierResponse> update(@Valid @RequestBody SupplierRequest request) {
        return Result.success("更新成功", supplierService.update(request));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        supplierService.deleteById(id);
        return Result.success("删除成功", null);
    }
}