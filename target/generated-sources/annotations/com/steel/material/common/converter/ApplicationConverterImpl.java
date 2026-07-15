package com.steel.material.common.converter;

import com.steel.material.dto.request.ApplicationRequest;
import com.steel.material.dto.response.ApplicationResponse;
import com.steel.material.entity.Application;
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
public class ApplicationConverterImpl implements ApplicationConverter {

    @Override
    public Application toEntity(ApplicationRequest request) {
        if ( request == null ) {
            return null;
        }

        Application application = new Application();

        application.setId( request.getId() );
        application.setName( request.getName() );
        application.setCode( request.getCode() );
        application.setType( request.getType() );
        application.setScene( request.getScene() );
        application.setRequirement( request.getRequirement() );
        application.setTypicalSteel( request.getTypicalSteel() );
        application.setMarketDemand( request.getMarketDemand() );
        application.setStatus( request.getStatus() );
        application.setRemark( request.getRemark() );

        return application;
    }

    @Override
    public ApplicationResponse toResponse(Application entity) {
        if ( entity == null ) {
            return null;
        }

        ApplicationResponse applicationResponse = new ApplicationResponse();

        applicationResponse.setId( entity.getId() );
        applicationResponse.setName( entity.getName() );
        applicationResponse.setCode( entity.getCode() );
        applicationResponse.setType( entity.getType() );
        applicationResponse.setScene( entity.getScene() );
        applicationResponse.setRequirement( entity.getRequirement() );
        applicationResponse.setTypicalSteel( entity.getTypicalSteel() );
        applicationResponse.setMarketDemand( entity.getMarketDemand() );
        applicationResponse.setStatus( entity.getStatus() );
        applicationResponse.setRemark( entity.getRemark() );
        applicationResponse.setCreateBy( entity.getCreateBy() );
        applicationResponse.setCreateTime( entity.getCreateTime() );
        applicationResponse.setUpdateBy( entity.getUpdateBy() );
        applicationResponse.setUpdateTime( entity.getUpdateTime() );

        return applicationResponse;
    }

    @Override
    public List<ApplicationResponse> toResponseList(List<Application> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ApplicationResponse> list = new ArrayList<ApplicationResponse>( entities.size() );
        for ( Application application : entities ) {
            list.add( toResponse( application ) );
        }

        return list;
    }

    @Override
    public void updateEntity(ApplicationRequest request, Application entity) {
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
        if ( request.getScene() != null ) {
            entity.setScene( request.getScene() );
        }
        if ( request.getRequirement() != null ) {
            entity.setRequirement( request.getRequirement() );
        }
        if ( request.getTypicalSteel() != null ) {
            entity.setTypicalSteel( request.getTypicalSteel() );
        }
        if ( request.getMarketDemand() != null ) {
            entity.setMarketDemand( request.getMarketDemand() );
        }
        if ( request.getStatus() != null ) {
            entity.setStatus( request.getStatus() );
        }
        if ( request.getRemark() != null ) {
            entity.setRemark( request.getRemark() );
        }
    }
}
