package com.steel.material.common.converter;

import com.steel.material.dto.request.ProductRequest;
import com.steel.material.dto.response.ProductResponse;
import com.steel.material.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * 产品对象转换器：Entity <-> DTO
 *
 * @author steel
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductConverter {

    /** Request -> Entity */
    Product toEntity(ProductRequest request);

    /** Entity -> Response */
    ProductResponse toResponse(Product entity);

    /** List<Entity> -> List<Response> */
    List<ProductResponse> toResponseList(List<Product> entities);

    /** 增量更新：将 Request 中的非空字段复制到已有 Entity */
    void updateEntity(ProductRequest request, @MappingTarget Product entity);
}