package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.dto.ClientRequest;
import com.creditapp.creditsystem.entity.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Интерфейс сервиса для управления сущностью Клиент.
 * Определяет контракт для операций создания, поиска, обновления и удаления клиентов.
 */
public interface ClientService {

    /**
     * Создает нового клиента, проверяя уникальность паспортных данных.
     * @param clientRequest DTO с данными клиента
     * @return созданный клиент
     */
    Client createClient(ClientRequest clientRequest);

    /**
     * Поиск клиента по ID.
     * @param id идентификатор клиента
     * @return Optional с клиентом или пустой если не найден
     */
    Optional<Client> getClientById(Long id);

    /**
     * Поиск клиентов по фамилии с пагинацией.
     * @param lastName часть фамилии для поиска
     * @param pageable параметры пагинации
     * @return страница клиентов, удовлетворяющих условию
     */
    Page<Client> searchClientsByLastName(String lastName, Pageable pageable);

    /**
     * Обновляет данные клиента по ID.
     * Проверяет уникальность паспортных данных, если изменены.
     * @param id идентификатор клиента
     * @param clientRequest DTO с новыми данными клиента
     * @return обновленный клиент
     */
    Client updateClient(Long id, ClientRequest clientRequest);

    /**
     * Удаляет клиента по ID.
     * @param id идентификатор клиента
     */
    void deleteClient(Long id);

    /**
     * Возвращает общее количество клиентов.
     * @return число клиентов
     */
    long countClients();
}