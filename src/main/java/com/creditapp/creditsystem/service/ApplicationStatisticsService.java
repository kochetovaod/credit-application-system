package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.dto.DashboardStatistics;
import com.creditapp.creditsystem.entity.ApplicationStatus;
import com.creditapp.creditsystem.entity.CreditApplication;
import org.springframework.data.domain.PageRequest;

import java.util.List;

/**
 * Интерфейс сервиса для предоставления статистики и аналитики по кредитным заявкам.
 */
public interface ApplicationStatisticsService {

    /**
     * Подсчет общего количества заявок.
     * @return количество заявок
     */
    long countApplications();

    /**
     * Подсчет количества заявок по статусу.
     * @param status статус заявки
     * @return количество заявок с данным статусом
     */
    long countApplicationsByStatus(ApplicationStatus status);

    /**
     * Получение последних заявок, отсортированных по дате создания.
     * @param limit максимальное количество заявок
     * @return список последних заявок
     */
    List<CreditApplication> findRecentApplications(int limit);

    /**
     * Получение статистики по заявкам в текстовом виде.
     * @return строка со статистикой по статусам заявок
     */
    String getStatistics();

    /**
     * Получение статистики в формате для дашборда.
     * @return объект со статистикой для отображения
     */
    DashboardStatistics getDashboardStatistics();
}