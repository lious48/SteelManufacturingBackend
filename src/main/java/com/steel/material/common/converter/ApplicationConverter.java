package com.steel.material.common.converter;

import com.steel.material.dto.request.ApplicationRequest;
import com.steel.material.dto.response.ApplicationResponse;
import com.steel.material.entity.Application;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * 应用领域对象转换器：Entity <-> DTO
 *
 * @author steel
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ApplicationConverter {

    /** Request -> Entity */
    Application toEntity(ApplicationRequest request);

    /** Entity -> Response */
    ApplicationResponse toResponse(Application entity);

    /** List<Entity> -> List<Response> */
    List<ApplicationResponse> toResponseList(List<Application> entities);

    /** 增量更新 */
    void updateEntity(ApplicationRequest request, @MappingTarget Application entity);
}