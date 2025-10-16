package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.dto.ClientRequest;
import com.creditapp.creditsystem.entity.Client;
import com.creditapp.creditsystem.exception.ClientAlreadyExistsException;
import com.creditapp.creditsystem.exception.ClientNotFoundException;
import com.creditapp.creditsystem.mapper.ClientMapper;
import com.creditapp.creditsystem.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Реализация сервиса для управления сущностью Клиент.
 * Обеспечивает создание, поиск, обновление и удаление клиентов.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    /**
     * Создает нового клиента, проверяя уникальность паспортных данных.
     * @param clientRequest DTO с данными клиента
     * @return созданный клиент
     * @throws ClientAlreadyExistsException если клиент с данными паспортного номера уже существует
     */
    @Override
    @Transactional
    public Client createClient(ClientRequest clientRequest) {
        log.info("Создание клиента: {} {}", clientRequest.getFirstName(), clientRequest.getLastName());
        checkPassportDataUniqueForCreate(clientRequest.getPassportData());

        Client client = clientMapper.toEntity(clientRequest);
        Client savedClient = clientRepository.save(client);
        log.info("Клиент создан с ID: {}", savedClient.getId());
        return savedClient;
    }

    /**
     * Поиск клиента по ID.
     * @param id идентификатор клиента
     * @return Optional с клиентом или пустой если не найден
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<Client> getClientById(Long id) {
        log.debug("Поиск клиента по ID: {}", id);
        return clientRepository.findById(id);
    }

    /**
     * Поиск клиентов по фамилии с пагинацией.
     * @param lastName часть фамилии для поиска
     * @param pageable параметры пагинации
     * @return страница клиентов, удовлетворяющих условию
     */
    @Override
    @Transactional(readOnly = true)
    public Page<Client> searchClientsByLastName(String lastName, Pageable pageable) {
        log.debug("Поиск клиентов по фамилии с пагинацией: {}", lastName);
        return clientRepository.findByLastNameContainingIgnoreCase(lastName, pageable);
    }

    /**
     * Обновляет данные клиента по ID.
     * Проверяет уникальность паспортных данных, если изменены.
     * @param id идентификатор клиента
     * @param clientRequest DTO с новыми данными клиента
     * @return обновленный клиент
     * @throws ClientNotFoundException если клиент не найден
     * @throws ClientAlreadyExistsException если изменён паспорт клиента на уже существующий
     */
    @Override
    @Transactional
    public Client updateClient(Long id, ClientRequest clientRequest) {
        log.info("Обновление клиента с ID: {}", id);
        Client existingClient = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException("Клиент с ID " + id + " не найден"));

        if (!existingClient.getPassportData().equals(clientRequest.getPassportData())) {
            checkPassportDataUniqueForUpdate(clientRequest.getPassportData(), id);
        }

        clientMapper.updateEntityFromDto(clientRequest, existingClient);

        Client updatedClient = clientRepository.save(existingClient);
        log.info("Клиент обновлен: {} {}", updatedClient.getFirstName(), updatedClient.getLastName());
        return updatedClient;
    }

    /**
     * Удаляет клиента по ID.
     * @param id идентификатор клиента
     * @throws ClientNotFoundException если клиент не найден
     */
    @Override
    @Transactional
    public void deleteClient(Long id) {
        log.info("Удаление клиента с ID: {}", id);
        if (!clientRepository.existsById(id)) {
            throw new ClientNotFoundException("Клиент с ID " + id + " не найден");
        }
        clientRepository.deleteById(id);
        log.info("Клиент удален");
    }

    /**
     * Возвращает общее количество клиентов.
     * @return число клиентов
     */
    @Override
    public long countClients() {
        return clientRepository.count();
    }

    /**
     * Проверяет уникальность паспортных данных при создании клиента.
     * @param passportData паспортные данные для проверки
     * @throws ClientAlreadyExistsException при дублировании
     */
    private void checkPassportDataUniqueForCreate(String passportData) {
        if (clientRepository.existsByPassportData(passportData)) {
            throw new ClientAlreadyExistsException("Клиент с паспортом " + passportData + " уже существует");
        }
    }

    /**
     * Проверяет уникальность паспортных данных при обновлении клиента.
     * @param passportData паспортные данные для проверки
     * @param currentClientId ID текущего клиента, чтобы исключить его из проверки
     * @throws ClientAlreadyExistsException при дублировании
     */
    private void checkPassportDataUniqueForUpdate(String passportData, Long currentClientId) {
        if (clientRepository.existsByPassportDataAndIdNot(passportData, currentClientId)) {
            throw new ClientAlreadyExistsException("Клиент с паспортом " + passportData + " уже существует");
        }
    }
}