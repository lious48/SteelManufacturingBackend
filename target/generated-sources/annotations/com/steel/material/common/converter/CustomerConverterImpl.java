package com.steel.material.common.converter;

import com.steel.material.dto.request.CustomerRequest;
import com.steel.material.dto.response.CustomerResponse;
import com.steel.material.entity.Customer;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-15T19:06:55+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Microsoft)"
)
@Component
public class CustomerConverterImpl implements CustomerConverter {

    @Override
    public Customer toEntity(CustomerRequest request) {
        if ( request == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setId( request.getId() );
        customer.setName( request.getName() );
        customer.setCode( request.getCode() );
        customer.setIndustry( request.getIndustry() );
        customer.setCreditCode( request.getCreditCode() );
        customer.setContactPerson( request.getContactPerson() );
        customer.setContactPhone( request.getContactPhone() );
        customer.setEmail( request.getEmail() );
        customer.setAddress( request.getAddress() );
        customer.setDemandDescription( request.getDemandDescription() );
        customer.setLevel( request.getLevel() );
        customer.setStatus( request.getStatus() );
        customer.setRemark( request.getRemark() );

        return customer;
    }

    @Override
    public CustomerResponse toResponse(Customer entity) {
        if ( entity == null ) {
            return null;
        }

        CustomerResponse customerResponse = new CustomerResponse();

        customerResponse.setId( entity.getId() );
        customerResponse.setName( entity.getName() );
        customerResponse.setCode( entity.getCode() );
        customerResponse.setIndustry( entity.getIndustry() );
        customerResponse.setCreditCode( entity.getCreditCode() );
        customerResponse.setContactPerson( entity.getContactPerson() );
        customerResponse.setContactPhone( entity.getContactPhone() );
        customerResponse.setEmail( entity.getEmail() );
        customerResponse.setAddress( entity.getAddress() );
        customerResponse.setDemandDescription( entity.getDemandDescription() );
        customerResponse.setLevel( entity.getLevel() );
        customerResponse.setStatus( entity.getStatus() );
        customerResponse.setRemark( entity.getRemark() );
        customerResponse.setCreateBy( entity.getCreateBy() );
        customerResponse.setCreateTime( entity.getCreateTime() );
        customerResponse.setUpdateBy( entity.getUpdateBy() );
        customerResponse.setUpdateTime( entity.getUpdateTime() );

        return customerResponse;
    }

    @Override
    public List<CustomerResponse> toResponseList(List<Customer> entities) {
        if ( entities == null ) {
            return null;
        }

        List<CustomerResponse> list = new ArrayList<CustomerResponse>( entities.size() );
        for ( Customer customer : entities ) {
            list.add( toResponse( customer ) );
        }

        return list;
    }

    @Override
    public void updateEntity(CustomerRequest request, Customer entity) {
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
        if ( request.getIndustry() != null ) {
            entity.setIndustry( request.getIndustry() );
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
        if ( request.getDemandDescription() != null ) {
            entity.setDemandDescription( request.getDemandDescription() );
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
