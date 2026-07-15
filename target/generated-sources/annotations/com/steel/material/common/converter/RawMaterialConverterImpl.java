package com.steel.material.common.converter;

import com.steel.material.dto.request.RawMaterialRequest;
import com.steel.material.dto.response.RawMaterialResponse;
import com.steel.material.entity.RawMaterial;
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
public class RawMaterialConverterImpl implements RawMaterialConverter {

    @Override
    public RawMaterial toEntity(RawMaterialRequest request) {
        if ( request == null ) {
            return null;
        }

        RawMaterial rawMaterial = new RawMaterial();

        rawMaterial.setId( request.getId() );
        rawMaterial.setName( request.getName() );
        rawMaterial.setCode( request.getCode() );
        rawMaterial.setType( request.getType() );
        rawMaterial.setChemicalComposition( request.getChemicalComposition() );
        rawMaterial.setPhysicalProperty( request.getPhysicalProperty() );
        rawMaterial.setOrigin( request.getOrigin() );
        rawMaterial.setUnit( request.getUnit() );
        rawMaterial.setStatus( request.getStatus() );
        rawMaterial.setRemark( request.getRemark() );

        return rawMaterial;
    }

    @Override
    public RawMaterialResponse toResponse(RawMaterial entity) {
        if ( entity == null ) {
            return null;
        }

        RawMaterialResponse rawMaterialResponse = new RawMaterialResponse();

        rawMaterialResponse.setId( entity.getId() );
        rawMaterialResponse.setName( entity.getName() );
        rawMaterialResponse.setCode( entity.getCode() );
        rawMaterialResponse.setType( entity.getType() );
        rawMaterialResponse.setChemicalComposition( entity.getChemicalComposition() );
        rawMaterialResponse.setPhysicalProperty( entity.getPhysicalProperty() );
        rawMaterialResponse.setOrigin( entity.getOrigin() );
        rawMaterialResponse.setUnit( entity.getUnit() );
        rawMaterialResponse.setStatus( entity.getStatus() );
        rawMaterialResponse.setRemark( entity.getRemark() );
        rawMaterialResponse.setCreateBy( entity.getCreateBy() );
        rawMaterialResponse.setCreateTime( entity.getCreateTime() );
        rawMaterialResponse.setUpdateBy( entity.getUpdateBy() );
        rawMaterialResponse.setUpdateTime( entity.getUpdateTime() );

        return rawMaterialResponse;
    }

    @Override
    public List<RawMaterialResponse> toResponseList(List<RawMaterial> entities) {
        if ( entities == null ) {
            return null;
        }

        List<RawMaterialResponse> list = new ArrayList<RawMaterialResponse>( entities.size() );
        for ( RawMaterial rawMaterial : entities ) {
            list.add( toResponse( rawMaterial ) );
        }

        return list;
    }

    @Override
    public void updateEntity(RawMaterialRequest request, RawMaterial entity) {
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
        if ( request.getType() != null ) {
            entity.setType( request.getType() );
        }
        if ( request.getChemicalComposition() != null ) {
            entity.setChemicalComposition( request.getChemicalComposition() );
        }
        if ( request.getPhysicalProperty() != null ) {
            entity.setPhysicalProperty( request.getPhysicalProperty() );
        }
        if ( request.getOrigin() != null ) {
            entity.setOrigin( request.getOrigin() );
        }
        if ( request.getUnit() != null ) {
            entity.setUnit( request.getUnit() );
        }
        if ( request.getStatus() != null ) {
            entity.setStatus( request.getStatus() );
        }
        if ( request.getRemark() != null ) {
            entity.setRemark( request.getRemark() );
        }
    }
}
