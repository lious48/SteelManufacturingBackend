package com.steel.material.service.impl;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.converter.SupplierConverter;
import com.steel.material.common.exception.BizException;
import com.steel.material.dto.request.SupplierRequest;
import com.steel.material.dto.response.SupplierResponse;
import com.steel.material.entity.Supplier;
import com.steel.material.repository.SupplierRepository;
import com.steel.material.service.SupplierService;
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
 * 供应商业务实现
 *
 * @author steel
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository repository;
    private final SupplierConverter converter;

    @Override
    public SupplierResponse findById(Long id) {
        Supplier entity = repository.findById(id)
                .orElseThrow(() -> new BizException("供应商不存在，ID：" + id));
        return converter.toResponse(entity);
    }

    @Override
    public PageResponse<SupplierResponse> findByPage(SupplierRequest request) {
        PageRequest pageRequest = PageRequest.of(
                request.getPageNum() - 1,
                request.getPageSize(),
                Sort.by(Sort.Direction.DESC, "createTime")
        );

        Page<Supplier> page = repository.search(request.getKeyword(), request.getType(), pageRequest);

        List<SupplierResponse> records = converter.toResponseList(page.getContent());
        return new PageResponse<>(records, request.getPageNum(), request.getPageSize(), page.getTotalElements());
    }

    @Override
    public List<SupplierResponse> findByType(String type) {
        List<Supplier> list = repository.findByTypeAndDeletedEquals(type, 0);
        return converter.toResponseList(list);
    }

    @Override
    @Transactional
    public SupplierResponse create(SupplierRequest request) {
        if (repository.existsByCodeAndDeletedEquals(request.getCode(), 0)) {
            throw new BizException("供应商编码已存在：" + request.getCode());
        }
        if (request.getCreditCode() != null && repository.existsByCreditCodeAndDeletedEquals(request.getCreditCode(), 0)) {
            throw new BizException("统一社会信用代码已存在：" + request.getCreditCode());
        }

        Supplier entity = converter.toEntity(request);
        entity.setDeleted(0);
        entity = repository.save(entity);
        log.info("[供应商] 创建成功：{} ({})", entity.getName(), entity.getCode());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public SupplierResponse update(SupplierRequest request) {
        Supplier entity = repository.findById(request.getId())
                .orElseThrow(() -> new BizException("供应商不存在，ID：" + request.getId()));

        if (request.getCode() != null && !request.getCode().equals(entity.getCode())) {
            Optional<Supplier> existing = repository.findByCodeAndDeletedEquals(request.getCode(), 0);
            if (existing.isPresent() && !existing.get().getId().equals(request.getId())) {
                throw new BizException("供应商编码已被占用：" + request.getCode());
            }
        }
        if (request.getCreditCode() != null && !request.getCreditCode().equals(entity.getCreditCode())) {
            Optional<Supplier> existing = repository.findByCreditCodeAndDeletedEquals(request.getCreditCode(), 0);
            if (existing.isPresent() && !existing.get().getId().equals(request.getId())) {
                throw new BizException("统一社会信用代码已被占用：" + request.getCreditCode());
            }
        }

        converter.updateEntity(request, entity);
        entity = repository.save(entity);
        log.info("[供应商] 更新成功：{}", entity.getName());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Supplier entity = repository.findById(id)
                .orElseThrow(() -> new BizException("供应商不存在，ID：" + id));
        entity.setDeleted(1);
        repository.save(entity);
        log.info("[供应商] 删除成功：{}", entity.getName());
    }
}