package com.creditapp.creditsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * DTO для передачи статистики дашборда.
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatistics {
    private long totalApplications;
    private long approvedApplications;
    private long newApplications;
    private long rejectedApplications;
    private long scoringApplications;
}