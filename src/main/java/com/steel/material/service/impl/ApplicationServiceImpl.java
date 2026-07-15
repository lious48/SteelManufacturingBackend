package com.steel.material.service.impl;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.converter.ApplicationConverter;
import com.steel.material.common.exception.BizException;
import com.steel.material.dto.request.ApplicationRequest;
import com.steel.material.dto.response.ApplicationResponse;
import com.steel.material.entity.Application;
import com.steel.material.repository.ApplicationRepository;
import com.steel.material.service.ApplicationService;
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
 * 应用领域业务实现
 *
 * @author steel
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository repository;
    private final ApplicationConverter converter;

    @Override
    public ApplicationResponse findById(Long id) {
        Application entity = repository.findById(id)
                .orElseThrow(() -> new BizException("应用领域不存在，ID：" + id));
        return converter.toResponse(entity);
    }

    @Override
    public PageResponse<ApplicationResponse> findByPage(ApplicationRequest request) {
        PageRequest pageRequest = PageRequest.of(
                request.getPageNum() - 1,
                request.getPageSize(),
                Sort.by(Sort.Direction.DESC, "createTime")
        );

        Page<Application> page = repository.search(request.getKeyword(), request.getType(), pageRequest);

        List<ApplicationResponse> records = converter.toResponseList(page.getContent());
        return new PageResponse<>(records, request.getPageNum(), request.getPageSize(), page.getTotalElements());
    }

    @Override
    public List<ApplicationResponse> findByType(String type) {
        List<Application> list = repository.findByTypeAndDeletedEquals(type, 0);
        return converter.toResponseList(list);
    }

    @Override
    @Transactional
    public ApplicationResponse create(ApplicationRequest request) {
        if (repository.existsByCodeAndDeletedEquals(request.getCode(), 0)) {
            throw new BizException("应用领域编码已存在：" + request.getCode());
        }

        Application entity = converter.toEntity(request);
        entity.setDeleted(0);
        entity = repository.save(entity);
        log.info("[应用领域] 创建成功：{} ({})", entity.getName(), entity.getCode());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public ApplicationResponse update(ApplicationRequest request) {
        Application entity = repository.findById(request.getId())
                .orElseThrow(() -> new BizException("应用领域不存在，ID：" + request.getId()));

        if (request.getCode() != null && !request.getCode().equals(entity.getCode())) {
            Optional<Application> existing = repository.findByCodeAndDeletedEquals(request.getCode(), 0);
            if (existing.isPresent() && !existing.get().getId().equals(request.getId())) {
                throw new BizException("应用领域编码已被占用：" + request.getCode());
            }
        }

        converter.updateEntity(request, entity);
        entity = repository.save(entity);
        log.info("[应用领域] 更新成功：{}", entity.getName());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Application entity = repository.findById(id)
                .orElseThrow(() -> new BizException("应用领域不存在，ID：" + id));
        entity.setDeleted(1);
        repository.save(entity);
        log.info("[应用领域] 删除成功：{}", entity.getName());
    }
}