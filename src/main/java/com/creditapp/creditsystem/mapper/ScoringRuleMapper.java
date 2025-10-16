package com.creditapp.creditsystem.mapper;

import com.creditapp.creditsystem.dto.ScoringRuleRequest;
import com.creditapp.creditsystem.dto.ScoringRuleResponse;
import com.creditapp.creditsystem.entity.ScoringRule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * Mapper interface for converting between ScoringRule entity and ScoringRule DTOs.
 */
@Mapper(componentModel = "spring")
public interface ScoringRuleMapper {

    /**
     * Convert ScoringRuleRequest DTO to ScoringRule entity.
     * @param dto the scoring rule request DTO
     * @return mapped ScoringRule entity
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    ScoringRule toEntity(ScoringRuleRequest dto);

    /**
     * Convert ScoringRule entity to ScoringRuleResponse DTO.
     * @param entity the scoring rule entity
     * @return mapped ScoringRuleResponse DTO
     */
    ScoringRuleResponse toResponse(ScoringRule entity);

    /**
     * Update the existing ScoringRule entity fields from ScoringRuleRequest DTO.
     * @param dto the scoring rule request DTO
     * @param entity the existing scoring rule entity to be updated
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateEntityFromDto(ScoringRuleRequest dto, @MappingTarget ScoringRule entity);
}