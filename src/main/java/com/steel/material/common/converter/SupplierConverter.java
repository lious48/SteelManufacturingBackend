package com.steel.material.common.converter;

import com.steel.material.dto.request.SupplierRequest;
import com.steel.material.dto.response.SupplierResponse;
import com.steel.material.entity.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * 供应商对象转换器：Entity <-> DTO
 *
 * @author steel
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface SupplierConverter {

    /** Request -> Entity */
    Supplier toEntity(SupplierRequest request);

    /** Entity -> Response */
    SupplierResponse toResponse(Supplier entity);

    /** List<Entity> -> List<Response> */
    List<SupplierResponse> toResponseList(List<Supplier> entities);

    /** 增量更新 */
    void updateEntity(SupplierRequest request, @MappingTarget Supplier entity);
}