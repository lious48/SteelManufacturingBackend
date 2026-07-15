package com.steel.material.common.converter;

import com.steel.material.dto.request.SupplierRequest;
import com.steel.material.dto.response.SupplierResponse;
import com.steel.material.entity.Supplier;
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
public class SupplierConverterImpl implements SupplierConverter {

    @Override
    public Supplier toEntity(SupplierRequest request) {
        if ( request == null ) {
            return null;
        }

        Supplier supplier = new Supplier();

        supplier.setId( request.getId() );
        supplier.setName( request.getName() );
        supplier.setCode( request.getCode() );
        supplier.setType( request.getType() );
        supplier.setCreditCode( request.getCreditCode() );
        supplier.setContactPerson( request.getContactPerson() );
        supplier.setContactPhone( request.getContactPhone() );
        supplier.setEmail( request.getEmail() );
        supplier.setAddress( request.getAddress() );
        supplier.setSupplyItems( request.getSupplyItems() );
        supplier.setLevel( request.getLevel() );
        supplier.setStatus( request.getStatus() );
        supplier.setRemark( request.getRemark() );

        return supplier;
    }

    @Override
    public SupplierResponse toResponse(Supplier entity) {
        if ( entity == null ) {
            return null;
        }

        SupplierResponse supplierResponse = new SupplierResponse();

        supplierResponse.setId( entity.getId() );
        supplierResponse.setName( entity.getName() );
        supplierResponse.setCode( entity.getCode() );
        supplierResponse.setType( entity.getType() );
        supplierResponse.setCreditCode( entity.getCreditCode() );
        supplierResponse.setContactPerson( entity.getContactPerson() );
        supplierResponse.setContactPhone( entity.getContactPhone() );
        supplierResponse.setEmail( entity.getEmail() );
        supplierResponse.setAddress( entity.getAddress() );
        supplierResponse.setSupplyItems( entity.getSupplyItems() );
        supplierResponse.setLevel( entity.getLevel() );
        supplierResponse.setStatus( entity.getStatus() );
        supplierResponse.setRemark( entity.getRemark() );
        supplierResponse.setCreateBy( entity.getCreateBy() );
        supplierResponse.setCreateTime( entity.getCreateTime() );
        supplierResponse.setUpdateBy( entity.getUpdateBy() );
        supplierResponse.setUpdateTime( entity.getUpdateTime() );

        return supplierResponse;
    }

    @Override
    public List<SupplierResponse> toResponseList(List<Supplier> entities) {
        if ( entities == null ) {
            return null;
        }

        List<SupplierResponse> list = new ArrayList<SupplierResponse>( entities.size() );
        for ( Supplier supplier : entities ) {
            list.add( toResponse( supplier ) );
        }

        return list;
    }

    @Override
    public void updateEntity(SupplierRequest request, Supplier entity) {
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
        if ( request.getCreditCode() != null ) {
            entity.setCreditCode( request.getCreditCode() );
        }
        if ( request.getContactPerson() != null ) {
            entity.setContactPerson( request.getContactPerson() );
        }
        if ( request.getContactPhone() != null ) {
            entity.setContactPhone( request.getContactPhone() );
        }
        if ( request.getEmail() != null ) {
            entity.setEmail( request.getEmail() );
        }
        if ( request.getAddress() != null ) {
            entity.setAddress( request.getAddress() );
        }
        if ( request.getSupplyItems() != null ) {
            entity.setSupplyItems( request.getSupplyItems() );
        }
        if ( request.getLevel() != null ) {
            entity.setLevel( request.getLevel() );
        }
        if ( request.getStatus() != null ) {
            entity.setStatus( request.getStatus() );
        }
        if ( request.getRemark() != null ) {
            entity.setRemark( request.getRemark() );
        }
    }
}
