package com.steel.material.service.impl;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.converter.RawMaterialConverter;
import com.steel.material.common.exception.BizException;
import com.steel.material.dto.request.RawMaterialRequest;
import com.steel.material.dto.response.RawMaterialResponse;
import com.steel.material.entity.RawMaterial;
import com.steel.material.repository.RawMaterialRepository;
import com.steel.material.service.RawMaterialService;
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
 * 原料业务实现
 *
 * @author steel
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RawMaterialServiceImpl implements RawMaterialService {

    private final RawMaterialRepository repository;
    private final RawMaterialConverter converter;

    @Override
    public RawMaterialResponse findById(Long id) {
        RawMaterial entity = repository.findById(id)
                .orElseThrow(() -> new BizException("原料不存在，ID：" + id));
        return converter.toResponse(entity);
    }

    @Override
    public PageResponse<RawMaterialResponse> findByPage(RawMaterialRequest request) {
        PageRequest pageRequest = PageRequest.of(
                request.getPageNum() - 1,
                request.getPageSize(),
                Sort.by(Sort.Direction.DESC, "createTime")
        );

        Page<RawMaterial> page = repository.search(request.getKeyword(), request.getType(), pageRequest);

        List<RawMaterialResponse> records = converter.toResponseList(page.getContent());
        return new PageResponse<>(records, request.getPageNum(), request.getPageSize(), page.getTotalElements());
    }

    @Override
    public List<RawMaterialResponse> findByType(String type) {
        List<RawMaterial> list = repository.findByTypeAndDeletedEquals(type, 0);
        return converter.toResponseList(list);
    }

    @Override
    @Transactional
    public RawMaterialResponse create(RawMaterialRequest request) {
        // 检查编码唯一性
        if (repository.existsByCodeAndDeletedEquals(request.getCode(), 0)) {
            throw new BizException("原料编码已存在：" + request.getCode());
        }

        RawMaterial entity = converter.toEntity(request);
        entity.setDeleted(0);
        entity = repository.save(entity);
        log.info("[原料] 创建成功：{} ({})", entity.getName(), entity.getCode());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public RawMaterialResponse update(RawMaterialRequest request) {
        RawMaterial entity = repository.findById(request.getId())
                .orElseThrow(() -> new BizException("原料不存在，ID：" + request.getId()));

        // 如果修改了编码，检查新编码唯一性
        if (request.getCode() != null && !request.getCode().equals(entity.getCode())) {
            Optional<RawMaterial> existing = repository.findByCodeAndDeletedEquals(request.getCode(), 0);
            if (existing.isPresent() && !existing.get().getId().equals(request.getId())) {
                throw new BizException("原料编码已被占用：" + request.getCode());
            }
        }

        converter.updateEntity(request, entity);
        entity = repository.save(entity);
        log.info("[原料] 更新成功：{}", entity.getName());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        RawMaterial entity = repository.findById(id)
                .orElseThrow(() -> new BizException("原料不存在，ID：" + id));
        entity.setDeleted(1);
        repository.save(entity);
        log.info("[原料] 删除成功：{}", entity.getName());
    }
}