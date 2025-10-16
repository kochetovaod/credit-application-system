package com.creditapp.creditsystem.repository;

import com.creditapp.creditsystem.entity.ApplicationStatus;
import com.creditapp.creditsystem.entity.CreditApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Репозиторий для сущности CreditApplication.
 * Предоставляет базовые CRUD операции и дополнительные методы для сложных запросов.
 */
@Repository
public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {

    /**
     * Поиск заявок по статусу.
     * @param status статус заявки
     * @return список кредитных заявок с указанным статусом
     */
    List<CreditApplication> findByStatus(ApplicationStatus status);

    /**
     * Пагинированный поиск заявок по статусу.
     * @param status статус заявки
     * @param pageable параметры пагинации и сортировки
     * @return страница заявок с указанным статусом
     */
    Page<CreditApplication> findByStatus(ApplicationStatus status, Pageable pageable);

    /**
     * Получение всех заявок клиента по его ID.
     * @param clientId ID клиента
     * @return список заявок клиента
     */
    List<CreditApplication> findByClientId(Long clientId);

    /**
     * Пагинированный поиск заявок клиента по ID.
     * @param clientId ID клиента
     * @param pageable параметры пагинации и сортировки
     * @return страница заявок клиента
     */
    Page<CreditApplication> findByClientId(Long clientId, Pageable pageable);

    /**
     * Поиск заявок с суммой больше указанной.
     * @param amount минимальная сумма заявки
     * @return список заявок с суммой больше amount
     */
    List<CreditApplication> findByAmountGreaterThan(BigDecimal amount);

    /**
     * Поиск заявок с суммой в заданном диапазоне.
     * @param minAmount минимальная сумма
     * @param maxAmount максимальная сумма
     * @return список заявок в диапазоне сумм
     */
    List<CreditApplication> findByAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);

    /**
     * Поиск заявок, созданных в интервале дат.
     * @param startDate начальная дата
     * @param endDate конечная дата
     * @return список заявок с датой создания в диапазоне
     */
    List<CreditApplication> findByCreationDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Поиск заявок клиента по ID и статусу.
     * @param clientId ID клиента
     * @param status статус заявки
     * @return список заявок, удовлетворяющих условиям
     */
    List<CreditApplication> findByClientIdAndStatus(Long clientId, ApplicationStatus status);

    /**
     * Пагинированное получение всех заявок, отсортированных по дате создания по убыванию.
     * @param pageable параметры пагинации и сортировки
     * @return страница заявок, отсортированных по дате создания
     */
    List<CreditApplication> findAllByOrderByCreationDateDesc(Pageable pageable);

    /**
     * Подсчет количества заявок с указанным статусом.
     * @param status статус заявки
     * @return количество заявок с данным статусом
     */
    @Query("SELECT COUNT(ca) FROM CreditApplication ca WHERE ca.status = :status")
    long countByStatus(@Param("status") ApplicationStatus status);

    /**
     * Получение всех заявок с присоединенным клиентом (fetch join) для оптимизации загрузки.
     * @return список заявок с полностью загруженным объектом клиента
     */
    @Query("SELECT ca FROM CreditApplication ca JOIN FETCH ca.client")
    List<CreditApplication> findAllWithClient();
    List<CreditApplication> findByClientIdOrderByCreationDateDesc(Long clientId, Pageable pageable);
    long countByClientId(Long clientId);

    /**
     * Подсчет заявок по ID клиента и статусу
     */
    long countByClientIdAndStatus(Long clientId, ApplicationStatus status);

}
