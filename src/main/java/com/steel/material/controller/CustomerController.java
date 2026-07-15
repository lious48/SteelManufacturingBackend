package com.steel.material.controller;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.base.Result;
import com.steel.material.dto.request.CustomerRequest;
import com.steel.material.dto.response.CustomerResponse;
import com.steel.material.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 客户管理 - REST API
 *
 * @author steel
 */
@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/{id}")
    public Result<CustomerResponse> getById(@PathVariable Long id) {
        return Result.success(customerService.findById(id));
    }

    @GetMapping
    public Result<PageResponse<CustomerResponse>> list(CustomerRequest request) {
        return Result.success(customerService.findByPage(request));
    }

    @GetMapping("/industry/{industry}")
    public Result<List<CustomerResponse>> listByIndustry(@PathVariable String industry) {
        return Result.success(customerService.findByIndustry(industry));
    }

    @PostMapping
    public Result<CustomerResponse> create(@Valid @RequestBody CustomerRequest request) {
        return Result.success("创建成功", customerService.create(request));
    }

    @PutMapping
    public Result<CustomerResponse> update(@Valid @RequestBody CustomerRequest request) {
        return Result.success("更新成功", customerService.update(request));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        customerService.deleteById(id);
        return Result.success("删除成功", null);
    }
}