package com.steel.material.common.converter;

import com.steel.material.dto.request.ProductRequest;
import com.steel.material.dto.response.ProductResponse;
import com.steel.material.entity.Product;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-15T19:06:56+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Microsoft)"
)
@Component
public class ProductConverterImpl implements ProductConverter {

    @Override
    public Product toEntity(ProductRequest request) {
        if ( request == null ) {
            return null;
        }

        Product product = new Product();

        product.setId( request.getId() );
        product.setName( request.getName() );
        product.setCode( request.getCode() );
        product.setCategory( request.getCategory() );
        product.setGrade( request.getGrade() );
        product.setStandard( request.getStandard() );
        product.setChemicalComposition( request.getChemicalComposition() );
        product.setMechanicalProperty( request.getMechanicalProperty() );
        product.setSpecification( request.getSpecification() );
        product.setProductionLine( request.getProductionLine() );
        product.setStatus( request.getStatus() );
        product.setRemark( request.getRemark() );

        return product;
    }

    @Override
    public ProductResponse toResponse(Product entity) {
        if ( entity == null ) {
            return null;
        }

        ProductResponse productResponse = new ProductResponse();

        productResponse.setId( entity.getId() );
        productResponse.setName( entity.getName() );
        productResponse.setCode( entity.getCode() );
        productResponse.setCategory( entity.getCategory() );
        productResponse.setGrade( entity.getGrade() );
        productResponse.setStandard( entity.getStandard() );
        productResponse.setChemicalComposition( entity.getChemicalComposition() );
        productResponse.setMechanicalProperty( entity.getMechanicalProperty() );
        productResponse.setSpecification( entity.getSpecification() );
        productResponse.setProductionLine( entity.getProductionLine() );
        productResponse.setStatus( entity.getStatus() );
        productResponse.setRemark( entity.getRemark() );
        productResponse.setCreateBy( entity.getCreateBy() );
        productResponse.setCreateTime( entity.getCreateTime() );
        productResponse.setUpdateBy( entity.getUpdateBy() );
        productResponse.setUpdateTime( entity.getUpdateTime() );

        return productResponse;
    }

    @Override
    public List<ProductResponse> toResponseList(List<Product> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ProductResponse> list = new ArrayList<ProductResponse>( entities.size() );
        for ( Product product : entities ) {
            list.add( toResponse( product ) );
        }

        return list;
    }

    @Override
    public void updateEntity(ProductRequest request, Product entity) {
        if ( request == null ) {
            return;
        }

        if ( request.getId() != null ) {
            entity.setId( request.getId() );
        }
        if ( request.getName() != null ) {
            entity.setName( request.getName() );
        }
        if ( request.getCode() != null ) {
            entity.setCode( request.getCode() );
        }
        if ( request.getCategory() != null ) {
            entity.setCategory( request.getCategory() );
        }
        if ( request.getGrade() != null ) {
            entity.setGrade( request.getGrade() );
        }
        if ( request.getStandard() != null ) {
            entity.setStandard( request.getStandard() );
        }
        if ( request.getChemicalComposition() != null ) {
            entity.setChemicalComposition( request.getChemicalComposition() );
        }
        if ( request.getMechanicalProperty() != null ) {
            entity.setMechanicalProperty( request.getMechanicalProperty() );
        }
        if ( request.getSpecification() != null ) {
            entity.setSpecification( request.getSpecification() );
        }
        if ( request.getProductionLine() != null ) {
            entity.setProductionLine( request.getProductionLine() );
        }
        if ( request.getStatus() != null ) {
            entity.setStatus( request.getStatus() );
        }
        if ( request.getRemark() != null ) {
            entity.setRemark( request.getRemark() );
        }
    }
}
