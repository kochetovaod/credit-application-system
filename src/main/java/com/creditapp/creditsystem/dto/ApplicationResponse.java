package com.creditapp.creditsystem.dto;

import com.creditapp.creditsystem.entity.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
/**
 * DTO для возврата данных кредитной заявки в ответах.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponse {
    private Long id;
    private ClientResponse client;
    private BigDecimal amount;
    private ApplicationStatus status;
    private LocalDateTime creationDate;
    private LocalDateTime decisionDate;
    private Integer score;
    private Long version;
}
