package com.creditapp.creditsystem.mapper;

import com.creditapp.creditsystem.dto.ClientRequest;
import com.creditapp.creditsystem.dto.ClientResponse;
import com.creditapp.creditsystem.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import java.time.LocalDate;

/**
 * Mapper interface for converting between Client entity and Client DTOs.
 */
@Mapper(componentModel = "spring")
public interface ClientMapper {

    /**
     * Convert ClientRequest DTO to Client entity.
     * @param dto the client request DTO
     * @return mapped Client entity
     */
    Client toEntity(ClientRequest dto);

    /**
     * Convert Client entity to ClientResponse DTO.
     * @param entity the client entity
     * @return mapped ClientResponse DTO
     */
    @Mapping(source = "birthDate", target = "birthDate", qualifiedByName = "localDateToString")
    @Mapping(source = "age", target = "age", qualifiedByName = "integerToString")
    ClientResponse toResponse(Client entity);

    /**
     * Update the existing Client entity fields from ClientRequest DTO.
     * @param dto the client request DTO
     * @param entity the existing client entity to be updated
     */
    void updateEntityFromDto(ClientRequest dto, @MappingTarget Client entity);

    /**
     * Convert LocalDate to String.
     * @param date the LocalDate to convert
     * @return string representation of the date
     */
    @Named("localDateToString")
    default String localDateToString(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.toString();
    }

    /**
     * Convert Integer to String.
     * @param value the Integer to convert
     * @return string representation of the integer
     */
    @Named("integerToString")
    default String integerToString(Integer value) {
        if (value == null) {
            return null;
        }
        return value.toString();
    }
    /**
     * Convert Client entity to ClientRequest DTO.
     * @param entity the client entity
     * @return mapped ClientRequest DTO
     */
    ClientRequest toDto(Client entity);
}