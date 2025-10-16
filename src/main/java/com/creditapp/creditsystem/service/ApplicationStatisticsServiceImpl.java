package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.dto.DashboardStatistics;
import com.creditapp.creditsystem.entity.ApplicationStatus;
import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.repository.CreditApplicationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Реализация сервиса для предоставления статистики и аналитики по кредитным заявкам.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicationStatisticsServiceImpl implements ApplicationStatisticsService {

    private final CreditApplicationRepository creditApplicationRepository;

    /**
     * Подсчет общего количества заявок.
     * @return количество заявок
     */
    @Override
    @Transactional(readOnly = true)
    public long countApplications() {
        return creditApplicationRepository.count();
    }

    /**
     * Подсчет количества заявок по статусу.
     * @param status статус заявки
     * @return количество заявок с данным статусом
     */
    @Override
    @Transactional(readOnly = true)
    public long countApplicationsByStatus(ApplicationStatus status) {
        return creditApplicationRepository.countByStatus(status);
    }

    /**
     * Получение последних заявок, отсортированных по дате создания.
     * @param limit максимальное количество заявок
     * @return список последних заявок
     */
    @Override
    @Transactional(readOnly = true)
    public List<CreditApplication> findRecentApplications(int limit) {
        log.debug("Получение последних {} заявок", limit);
        return creditApplicationRepository.findAllByOrderByCreationDateDesc(PageRequest.of(0, limit));
    }

    /**
     * Получение статистики по заявкам в текстовом виде.
     * @return строка со статистикой по статусам заявок
     */
    @Override
    @Transactional(readOnly = true)
    public String getStatistics() {
        long total = countApplications();
        long newCount = countApplicationsByStatus(ApplicationStatus.NEW);
        long approvedCount = countApplicationsByStatus(ApplicationStatus.APPROVED);
        long rejectedCount = countApplicationsByStatus(ApplicationStatus.REJECTED);
        long scoringCount = countApplicationsByStatus(ApplicationStatus.SCORING);

        return String.format(
                "Статистика заявок:\nВсего: %d\nНовых: %d\nНа скоринге: %d\nОдобрено: %d\nОтклонено: %d",
                total, newCount, scoringCount, approvedCount, rejectedCount
        );
    }

    /**
     * Получение статистики в формате для дашборда.
     * @return объект со статистикой для отображения
     */
    @Override
    @Transactional(readOnly = true)
    public DashboardStatistics getDashboardStatistics() {
        long totalApplications = countApplications();
        long approvedApplications = countApplicationsByStatus(ApplicationStatus.APPROVED);
        long newApplications = countApplicationsByStatus(ApplicationStatus.NEW);
        long rejectedApplications = countApplicationsByStatus(ApplicationStatus.REJECTED);
        long scoringApplications = countApplicationsByStatus(ApplicationStatus.SCORING);

        return DashboardStatistics.builder()
                .totalApplications(totalApplications)
                .approvedApplications(approvedApplications)
                .newApplications(newApplications)
                .rejectedApplications(rejectedApplications)
                .scoringApplications(scoringApplications)
                .build();
    }
}