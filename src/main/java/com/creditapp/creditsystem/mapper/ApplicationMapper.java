package com.creditapp.creditsystem.mapper;

import com.creditapp.creditsystem.dto.ApplicationResponse;
import com.creditapp.creditsystem.dto.ClientResponse;
import com.creditapp.creditsystem.entity.CreditApplication;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * Mapper interface for converting between CreditApplication entity and ApplicationResponse DTO.
 */
@Mapper(componentModel = "spring", uses = {ClientMapper.class})
public interface ApplicationMapper {

    /**
     * Convert CreditApplication entity to ApplicationResponse DTO.
     * @param entity the credit application entity
     * @return mapped ApplicationResponse DTO
     */
    @Mapping(source = "client", target = "client")
    @Mapping(source = "creationDate", target = "creationDate")
    @Mapping(source = "decisionDate", target = "decisionDate")
    ApplicationResponse toResponse(CreditApplication entity);

    /**
     * Convert CreditApplicationRequest DTO to CreditApplication entity.
     * Note: This method might need additional logic for client lookup
     * @param dto the credit application request DTO
     * @return mapped CreditApplication entity
     */
    // CreditApplication toEntity(CreditApplicationRequest dto);
}