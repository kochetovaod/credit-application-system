package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.dto.ApplicationStats;
import com.creditapp.creditsystem.dto.CreditApplicationRequest;
import com.creditapp.creditsystem.entity.ApplicationStatus;
import com.creditapp.creditsystem.entity.Client;
import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.exception.ClientNotFoundException;
import com.creditapp.creditsystem.exception.CreditApplicationNotFoundException;
import com.creditapp.creditsystem.repository.ClientRepository;
import com.creditapp.creditsystem.repository.CreditApplicationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

/**
 * Реализация сервиса для управления базовыми операциями с кредитными заявками.
 * Отвечает за CRUD операции и базовые запросы.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicationManagementServiceImpl implements ApplicationManagementService {

    private final CreditApplicationRepository creditApplicationRepository;
    private final ClientRepository clientRepository;

    /**
     * Создает новую кредитную заявку для существующего клиента.
     * @param request DTO с данными заявки
     * @return созданная кредитная заявка
     * @throws ClientNotFoundException если клиент не найден по паспортным данным
     */
    @Override
    @Transactional
    public CreditApplication createApplication(@Valid CreditApplicationRequest request) {
        log.info("Создание кредитной заявки: {}", request);

        Client client = clientRepository.findByPassportData(request.getPassportData())
                .orElseThrow(() -> new ClientNotFoundException("Клиент с паспортом " + request.getPassportData() + " не найден"));

        CreditApplication application = new CreditApplication(client, request.getAmount());
        application.setStatus(ApplicationStatus.NEW);

        CreditApplication savedApplication = creditApplicationRepository.save(application);
        log.info("Заявка создана с ID: {}", savedApplication.getId());
        return savedApplication;
    }

    /**
     * Получить кредитную заявку по ее идентификатору.
     * @param id ID заявки
     * @return кредитная заявка
     * @throws CreditApplicationNotFoundException если заявка не найдена
     */
    @Override
    @Transactional(readOnly = true)
    public CreditApplication getApplicationById(Long id) {
        log.debug("Поиск заявки по ID: {}", id);
        return creditApplicationRepository.findById(id)
                .orElseThrow(() -> new CreditApplicationNotFoundException("Заявка с ID " + id + " не найдена"));
    }

    /**
     * Получение страницы всех заявок с пагинацией.
     * @param pageRequest параметры страницы
     * @return страница заявок
     */
    @Override
    @Transactional(readOnly = true)
    public Page<CreditApplication> getApplicationsPage(PageRequest pageRequest) {
        log.debug("Получение всех заявок по странице: {}", pageRequest);
        return creditApplicationRepository.findAll(pageRequest);
    }

    /**
     * Получение страницы заявок с указанным статусом.
     * @param status статус заявки
     * @param pageRequest параметры страницы
     * @return страница заявок данного статуса
     */
    @Override
    @Transactional(readOnly = true)
    public Page<CreditApplication> getApplicationsByStatus(ApplicationStatus status, PageRequest pageRequest) {
        log.debug("Поиск заявок по статусу: {}, страница: {}", status, pageRequest);
        return creditApplicationRepository.findByStatus(status, pageRequest);
    }

    /**
     * Получение всех заявок клиента по ID.
     * @param clientId ID клиента
     * @return список заявок клиента
     */
    @Override
    @Transactional(readOnly = true)
    public List<CreditApplication> getClientApplications(Long clientId) {
        log.debug("Получение заявок клиента с ID: {}", clientId);
        return creditApplicationRepository.findByClientId(clientId);
    }

    /**
     * Получение последних заявок клиента с ограничением по количеству.
     * @param clientId ID клиента
     * @param limit максимальное количество заявок
     * @return список последних заявок клиента
     */
    @Override
    @Transactional(readOnly = true)
    public List<CreditApplication> getRecentApplicationsByClientId(Long clientId, int limit) {
        log.debug("Получение последних {} заявок клиента с ID: {}", limit, clientId);
        Pageable pageable = PageRequest.of(0, limit);
        return creditApplicationRepository.findByClientIdOrderByCreationDateDesc(clientId, pageable);
    }

    /**
     * Получение статистики по заявкам клиента.
     * @param clientId ID клиента
     * @return статистика заявок клиента
     */
    @Override
    @Transactional(readOnly = true)
    public ApplicationStats getApplicationStatsByClientId(Long clientId) {
        log.debug("Получение статистики заявок для клиента с ID: {}", clientId);

        long total = creditApplicationRepository.countByClientId(clientId);
        long approved = creditApplicationRepository.countByClientIdAndStatus(clientId, ApplicationStatus.APPROVED);
        long pending = creditApplicationRepository.countByClientIdAndStatus(clientId, ApplicationStatus.SCORING) +
                creditApplicationRepository.countByClientIdAndStatus(clientId, ApplicationStatus.NEW);
        long rejected = creditApplicationRepository.countByClientIdAndStatus(clientId, ApplicationStatus.REJECTED);

        return new ApplicationStats(total, approved, pending, rejected);
    }

    /**
     * Обновление статуса заявки.
     * @param id ID заявки
     * @param newStatus новый статус
     * @return обновленная заявка
     * @throws CreditApplicationNotFoundException если заявка не найдена
     */
    @Override
    @Transactional
    public CreditApplication updateApplicationStatus(Long id, ApplicationStatus newStatus) {
        log.info("Обновление статуса заявки {} на {}", id, newStatus);
        CreditApplication application = getApplicationById(id);
        application.setStatus(newStatus);
        return creditApplicationRepository.save(application);
    }

    /**
     * Поиск заявок по диапазону суммы кредита.
     * @param minAmount минимальная сумма
     * @param maxAmount максимальная сумма
     * @return список заявок, попадающих в диапазон
     */
    @Override
    @Transactional(readOnly = true)
    public List<CreditApplication> getApplicationsByAmountRange(BigDecimal minAmount, BigDecimal maxAmount) {
        log.debug("Поиск заявок по сумме от {} до {}", minAmount, maxAmount);
        return creditApplicationRepository.findByAmountBetween(minAmount, maxAmount);
    }
    @Override
    @Transactional
    public CreditApplication updateApplication(Long id, CreditApplicationRequest request) {
        log.info("Обновление заявки с ID: {}", id);
        CreditApplication existingApplication = getApplicationById(id);

        // Можно обновить только сумму, так как паспортные данные привязаны к клиенту
        existingApplication.setAmount(request.getAmount());

        CreditApplication updatedApplication = creditApplicationRepository.save(existingApplication);
        log.info("Заявка обновлена: ID={}, Новая сумма={}", updatedApplication.getId(), updatedApplication.getAmount());
        return updatedApplication;
    }
}