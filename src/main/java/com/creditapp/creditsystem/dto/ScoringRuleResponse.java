package com.creditapp.creditsystem.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * DTO для возврата данных правила скоринга в ответах.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ScoringRuleResponse {
    private Long id;
    private String ruleName;
    private String conditionDescription;
    private Integer points;
    private Boolean active;
    private Long version;
}