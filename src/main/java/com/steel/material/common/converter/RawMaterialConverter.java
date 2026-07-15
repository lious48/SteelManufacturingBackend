package com.steel.material.common.converter;

import com.steel.material.dto.request.RawMaterialRequest;
import com.steel.material.dto.response.RawMaterialResponse;
import com.steel.material.entity.RawMaterial;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * 原料对象转换器：Entity <-> DTO
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface RawMaterialConverter {

    /** Request -> Entity */
    RawMaterial toEntity(RawMaterialRequest request);

    /** Entity -> Response */
    RawMaterialResponse toResponse(RawMaterial entity);

    /** List<Entity> -> List<Response> */
    List<RawMaterialResponse> toResponseList(List<RawMaterial> entities);

    /** 增量更新：将 Request 中的非空字段复制到已有 Entity */
    void updateEntity(RawMaterialRequest request, @MappingTarget RawMaterial entity);
}
