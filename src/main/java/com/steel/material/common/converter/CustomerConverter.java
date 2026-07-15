package com.steel.material.common.converter;

import com.steel.material.dto.request.CustomerRequest;
import com.steel.material.dto.response.CustomerResponse;
import com.steel.material.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * 客户对象转换器：Entity <-> DTO
 *
 * @author steel
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CustomerConverter {

    /** Request -> Entity */
    Customer toEntity(CustomerRequest request);

    /** Entity -> Response */
    CustomerResponse toResponse(Customer entity);

    /** List<Entity> -> List<Response> */
    List<CustomerResponse> toResponseList(List<Customer> entities);

    /** 增量更新 */
    void updateEntity(CustomerRequest request, @MappingTarget Customer entity);
}