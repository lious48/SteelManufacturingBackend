package com.steel.material.service.impl;

import com.steel.material.common.base.PageResponse;
import com.steel.material.common.converter.CustomerConverter;
import com.steel.material.common.exception.BizException;
import com.steel.material.dto.request.CustomerRequest;
import com.steel.material.dto.response.CustomerResponse;
import com.steel.material.entity.Customer;
import com.steel.material.repository.CustomerRepository;
import com.steel.material.service.CustomerService;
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
 * 客户业务实现
 *
 * @author steel
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final CustomerConverter converter;

    @Override
    public CustomerResponse findById(Long id) {
        Customer entity = repository.findById(id)
                .orElseThrow(() -> new BizException("客户不存在，ID：" + id));
        return converter.toResponse(entity);
    }

    @Override
    public PageResponse<CustomerResponse> findByPage(CustomerRequest request) {
        PageRequest pageRequest = PageRequest.of(
                request.getPageNum() - 1,
                request.getPageSize(),
                Sort.by(Sort.Direction.DESC, "createTime")
        );

        Page<Customer> page = repository.search(request.getKeyword(), request.getIndustry(), pageRequest);

        List<CustomerResponse> records = converter.toResponseList(page.getContent());
        return new PageResponse<>(records, request.getPageNum(), request.getPageSize(), page.getTotalElements());
    }

    @Override
    public List<CustomerResponse> findByIndustry(String industry) {
        List<Customer> list = repository.findByIndustryAndDeletedEquals(industry, 0);
        return converter.toResponseList(list);
    }

    @Override
    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        if (repository.existsByCodeAndDeletedEquals(request.getCode(), 0)) {
            throw new BizException("客户编码已存在：" + request.getCode());
        }
        if (request.getCreditCode() != null && repository.existsByCreditCodeAndDeletedEquals(request.getCreditCode(), 0)) {
            throw new BizException("统一社会信用代码已存在：" + request.getCreditCode());
        }

        Customer entity = converter.toEntity(request);
        entity.setDeleted(0);
        entity = repository.save(entity);
        log.info("[客户] 创建成功：{} ({})", entity.getName(), entity.getCode());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public CustomerResponse update(CustomerRequest request) {
        Customer entity = repository.findById(request.getId())
                .orElseThrow(() -> new BizException("客户不存在，ID：" + request.getId()));

        if (request.getCode() != null && !request.getCode().equals(entity.getCode())) {
            Optional<Customer> existing = repository.findByCodeAndDeletedEquals(request.getCode(), 0);
            if (existing.isPresent() && !existing.get().getId().equals(request.getId())) {
                throw new BizException("客户编码已被占用：" + request.getCode());
            }
        }
        if (request.getCreditCode() != null && !request.getCreditCode().equals(entity.getCreditCode())) {
            Optional<Customer> existing = repository.findByCreditCodeAndDeletedEquals(request.getCreditCode(), 0);
            if (existing.isPresent() && !existing.get().getId().equals(request.getId())) {
                throw new BizException("统一社会信用代码已被占用：" + request.getCreditCode());
            }
        }

        converter.updateEntity(request, entity);
        entity = repository.save(entity);
        log.info("[客户] 更新成功：{}", entity.getName());
        return converter.toResponse(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Customer entity = repository.findById(id)
                .orElseThrow(() -> new BizException("客户不存在，ID：" + id));
        entity.setDeleted(1);
        repository.save(entity);
        log.info("[客户] 删除成功：{}", entity.getName());
    }
}