package com.creditapp.creditsystem.repository;

import com.creditapp.creditsystem.entity.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для работы с сущностью Client.
 * Предоставляет стандартные CRUD операции и кастомные запросы для поиска и проверки уникальности.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // ... все методы остаются без изменений ...
    // Существующий код полностью сохраняется

    /**
     * Поиск клиента по номеру паспорта.
     * @param passportData номер паспорта
     * @return Optional с клиентом, если найден
     */
    Optional<Client> findByPassportData(String passportData);

    /**
     * Поиск клиента по email.
     * @param email электронная почта клиента
     * @return Optional с клиентом, если найден
     */
    Optional<Client> findByEmail(String email);

    /**
     * Поиск клиентов по части фамилии (без учета регистра) с поддержкой пагинации.
     * @param lastName часть фамилии для поиска
     * @param pageable параметры пагинации и сортировки
     * @return Страница клиентов, соответствующих условию
     */
    Page<Client> findByLastNameContainingIgnoreCase(String lastName, Pageable pageable);

    /**
     * Поиск клиентов по части имени и фамилии (без учета регистра).
     * @param firstName часть имени для поиска
     * @param lastName часть фамилии для поиска
     * @return Список клиентов, соответствующих условию
     */
    List<Client> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(String firstName, String lastName);

    /**
     * Поиск клиента по ID с загрузкой связанных кредитных заявок (applications) с помощью JOIN FETCH.
     * Позволяет избежать N+1 проблемы при получении связанной информации.
     * @param id идентификатор клиента
     * @return Optional с клиентом и его кредитными заявками
     */
    @Query("SELECT c FROM Client c LEFT JOIN FETCH c.applications WHERE c.id = :id")
    Optional<Client> findByIdWithApplications(@Param("id") Long id);

    /**
     * Проверка существования клиента с указанным номером паспорта.
     * @param passportData номер паспорта
     * @return true, если клиент с таким паспортом существует
     */
    boolean existsByPassportData(String passportData);

    /**
     * Проверка существования клиента с номером паспорта, отличным от текущего клиента по ID.
     * Используется, например, при обновлении данных, чтобы избежать конфликта.
     * @param passportData номер паспорта
     * @param currentClientId ID текущего клиента, которого нужно исключить из проверки
     * @return true, если существует другой клиент с таким паспортом
     */
    boolean existsByPassportDataAndIdNot(String passportData, Long currentClientId);
}