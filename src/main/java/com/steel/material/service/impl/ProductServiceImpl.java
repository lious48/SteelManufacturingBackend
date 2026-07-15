package com.steel.material.service.impl;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.converter.ProductConverter;
import com.steel.material.common.exception.BizException;
import com.steel.material.dto.request.ProductRequest;
import com.steel.material.dto.response.ProductResponse;
import com.steel.material.entity.Product;
import com.steel.material.repository.ProductRepository;
import com.steel.material.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 产品业务实现
 *
 * @author steel
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProductConverter converter;

    @Override
    public ProductResponse findById(Long id) {
        Product entity = repository.findById(id)
                .orElseThrow(() -> new BizException("产品不存在，ID：" + id));
        return converter.toResponse(entity);
    }

    @Override
    public PageResponse<ProductResponse> findByPage(ProductRequest request) {
        PageRequest pageRequest = PageRequest.of(
                request.getPageNum() - 1,
                request.getPageSize(),
                Sort.by(Sort.Direction.DESC, "createTime")
        );

        Page<Product> page = repository.search(request.getKeyword(), request.getCategory(), pageRequest);

        List<ProductResponse> records = converter.toResponseList(page.getContent());
        return new PageResponse<>(records, request.getPageNum(), request.getPageSize(), page.getTotalElements());
    }

    @Override
    public List<ProductResponse> findByCategory(String category) {
        List<Product> list = repository.findByCategoryAndDeletedEquals(category, 0);
        return converter.toResponseList(list);
    }

    @Override
    @Transactional
    public ProductResponse create(ProductRequest request) {
        if (repository.existsByCodeAndDeletedEquals(request.getCode(), 0)) {
            throw new BizException("产品编码已存在：" + request.getCode());
        }

        Product entity = converter.toEntity(request);
        entity.setDeleted(0);
        entity = repository.save(entity);
        log.info("[产品] 创建成功：{} ({})", entity.getName(), entity.getCode());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public ProductResponse update(ProductRequest request) {
        Product entity = repository.findById(request.getId())
                .orElseThrow(() -> new BizException("产品不存在，ID：" + request.getId()));

        if (request.getCode() != null && !request.getCode().equals(entity.getCode())) {
            Optional<Product> existing = repository.findByCodeAndDeletedEquals(request.getCode(), 0);
            if (existing.isPresent() && !existing.get().getId().equals(request.getId())) {
                throw new BizException("产品编码已被占用：" + request.getCode());
            }
        }

        converter.updateEntity(request, entity);
        entity = repository.save(entity);
        log.info("[产品] 更新成功：{}", entity.getName());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Product entity = repository.findById(id)
                .orElseThrow(() -> new BizException("产品不存在，ID：" + id));
        entity.setDeleted(1);
        repository.save(entity);
        log.info("[产品] 删除成功：{}", entity.getName());
    }
}