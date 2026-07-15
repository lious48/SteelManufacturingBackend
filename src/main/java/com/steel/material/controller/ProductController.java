package com.steel.material.controller;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.base.Result;
import com.steel.material.dto.request.ProductRequest;
import com.steel.material.dto.response.ProductResponse;
import com.steel.material.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 产品管理 - REST API
 *
 * @author steel
 */
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{id}")
    public Result<ProductResponse> getById(@PathVariable Long id) {
        return Result.success(productService.findById(id));
    }

    @GetMapping
    public Result<PageResponse<ProductResponse>> list(ProductRequest request) {
        return Result.success(productService.findByPage(request));
    }

    @GetMapping("/category/{category}")
    public Result<List<ProductResponse>> listByCategory(@PathVariable String category) {
        return Result.success(productService.findByCategory(category));
    }

    @PostMapping
    public Result<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        return Result.success("创建成功", productService.create(request));
    }

    @PutMapping
    public Result<ProductResponse> update(@Valid @RequestBody ProductRequest request) {
        return Result.success("更新成功", productService.update(request));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        productService.deleteById(id);
        return Result.success("删除成功", null);
    }
}