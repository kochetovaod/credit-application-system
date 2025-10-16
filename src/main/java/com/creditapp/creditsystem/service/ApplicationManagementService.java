package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.dto.ApplicationStats;
import com.creditapp.creditsystem.dto.CreditApplicationRequest;
import com.creditapp.creditsystem.entity.ApplicationStatus;
import com.creditapp.creditsystem.entity.CreditApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;

/**
 * Интерфейс сервиса для управления операциями с кредитными заявками.
 */
public interface ApplicationManagementService {

    CreditApplication createApplication(CreditApplicationRequest request);
    CreditApplication getApplicationById(Long id);
    Page<CreditApplication> getApplicationsPage(PageRequest pageRequest);
    Page<CreditApplication> getApplicationsByStatus(ApplicationStatus status, PageRequest pageRequest);
    List<CreditApplication> getClientApplications(Long clientId);

    // Новые методы для страницы просмотра клиента
    List<CreditApplication> getRecentApplicationsByClientId(Long clientId, int limit);
    ApplicationStats getApplicationStatsByClientId(Long clientId);

    CreditApplication updateApplicationStatus(Long id, ApplicationStatus newStatus);
    List<CreditApplication> getApplicationsByAmountRange(BigDecimal minAmount, BigDecimal maxAmount);
    /**
     * Обновляет данные заявки по ID.
     * @param id идентификатор заявки
     * @param request DTO с новыми данными заявки
     * @return обновленная заявка
     */
    CreditApplication updateApplication(Long id, CreditApplicationRequest request);
}