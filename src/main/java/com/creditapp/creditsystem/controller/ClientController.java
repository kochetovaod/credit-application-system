package com.creditapp.creditsystem.controller;

import com.creditapp.creditsystem.dto.ApplicationResponse;
import com.creditapp.creditsystem.dto.ClientRequest;
import com.creditapp.creditsystem.dto.ClientResponse;
import com.creditapp.creditsystem.dto.ApplicationStats; // Добавлен импорт
import com.creditapp.creditsystem.entity.Client;
import com.creditapp.creditsystem.entity.CreditApplication; // Добавлен импорт
import com.creditapp.creditsystem.exception.ClientNotFoundException;
import com.creditapp.creditsystem.mapper.ClientMapper;
import com.creditapp.creditsystem.mapper.ApplicationMapper;
import com.creditapp.creditsystem.service.ClientService;
import com.creditapp.creditsystem.service.ApplicationManagementService; // Добавлен импорт
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Контроллер для управления клиентами.
 * Реализует списки, создание, обновление, удаление и поиск клиентов
 * с поддержкой валидации и обработкой ошибок.
 */
@Controller
@RequestMapping("/clients")
@RequiredArgsConstructor
@Slf4j
public class ClientController {

    private final ClientService clientService;
    private final ClientMapper clientMapper;
    private final ApplicationManagementService applicationManagementService; // Добавлена зависимость
    private final ApplicationMapper applicationMapper;

    private static final String CLIENTS_LIST_VIEW = "clients/list";
    private static final String CLIENTS_FORM_VIEW = "clients/form";
    private static final String CLIENTS_VIEW_VIEW = "clients/view";
    private static final String TITLE_ATTR = "title";
    private static final String CLIENT_REQUEST_ATTR = "clientRequest";
    private static final String CLIENT_ATTR = "client";

    /**
     * Отображение списка клиентов с пагинацией.
     */
    @GetMapping
    public String listClients(@RequestParam(value = "page", defaultValue = "0") int page,
                              @RequestParam(value = "size", defaultValue = "10") int size,
                              Model model) {
        return prepareClientListModel("", page, size, model, "Список клиентов");
    }

    /**
     * Форма создания нового клиента.
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute(CLIENT_REQUEST_ATTR, new ClientRequest());
        model.addAttribute(TITLE_ATTR, "Новый клиент");
        return CLIENTS_FORM_VIEW;
    }

    /**
     * Обработка создания нового клиента с валидацией.
     */
    @PostMapping
    public String createClient(@Valid @ModelAttribute(CLIENT_REQUEST_ATTR) ClientRequest clientRequest,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute(TITLE_ATTR, "Новый клиент");
            return CLIENTS_FORM_VIEW;
        }
        clientService.createClient(clientRequest);
        redirectAttributes.addFlashAttribute("successMessage", "Клиент успешно создан!");
        return "redirect:/clients";
    }

    /**
     * Просмотр данных клиента.
     */
    @GetMapping("/{id}")
    public String viewClient(@PathVariable Long id, Model model) {
        Client client = clientService.getClientById(id)
                .orElseThrow(() -> new ClientNotFoundException("Клиент с ID " + id + " не найден"));
        ClientResponse clientResponse = clientMapper.toResponse(client);

        // Получаем статистику по заявкам
        ApplicationStats stats = applicationManagementService.getApplicationStatsByClientId(id);

        // Получаем последние заявки
        List<CreditApplication> recentApplications = applicationManagementService.getRecentApplicationsByClientId(id, 5);

        model.addAttribute(CLIENT_ATTR, clientResponse);
        model.addAttribute("applicationsStats", stats);
        model.addAttribute("recentApplications", recentApplications);
        model.addAttribute(TITLE_ATTR, "Данные клиента");
        return CLIENTS_VIEW_VIEW;
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Client client = clientService.getClientById(id)
                .orElseThrow(() -> new ClientNotFoundException("Клиент с ID " + id + " не найден"));
        ClientRequest clientRequest = clientMapper.toDto(client);

        // Получаем количество заявок для отображения в форме редактирования
        long applicationsCount = applicationManagementService.getApplicationStatsByClientId(id).getTotal();

        model.addAttribute(CLIENT_REQUEST_ATTR, clientRequest);
        model.addAttribute("applicationsCount", applicationsCount);
        model.addAttribute(TITLE_ATTR, "Редактирование клиента");
        return CLIENTS_FORM_VIEW;
    }

    /**
     * Обработка обновления клиента с валидацией.
     */
    @PostMapping("/{id}")
    public String updateClient(@PathVariable Long id,
                               @Valid @ModelAttribute(CLIENT_REQUEST_ATTR) ClientRequest clientRequest,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute(TITLE_ATTR, "Редактирование клиента");
            return CLIENTS_FORM_VIEW;
        }
        clientService.updateClient(id, clientRequest);
        redirectAttributes.addFlashAttribute("successMessage", "Клиент успешно обновлен!");
        return "redirect:/clients";
    }

    /**
     * Удаление клиента с обработкой исключений при ошибках целостности данных.
     */
    @PostMapping("/{id}/delete")
    public String deleteClient(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.deleteClient(id);
            redirectAttributes.addFlashAttribute("successMessage", "Клиент успешно удален!");
        } catch (ClientNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Невозможно удалить клиента из-за связанных данных.");
        }
        return "redirect:/clients";
    }

    /**
     * Поиск клиентов по фамилии с пагинацией.
     */
    @GetMapping("/search")
    public String searchClients(@RequestParam String lastName,
                                @RequestParam(value = "page", defaultValue = "0") int page,
                                @RequestParam(value = "size", defaultValue = "10") int size,
                                Model model) {
        return prepareClientListModel(lastName, page, size, model, "Результаты поиска: " + lastName);
    }

    /**
     * Вспомогательный метод для подготовки модели со списком клиентов и пагинацией.
     *
     * @param lastName имя для поиска
     * @param page номер страницы
     * @param size размер страницы
     * @param model модель данных
     * @param title заголовок страницы
     * @return имя view для списка клиентов
     */
    private String prepareClientListModel(String lastName, int page, int size, Model model, String title) {
        Page<Client> clientsPage = clientService.searchClientsByLastName(lastName, PageRequest.of(page, size));
        List<ClientResponse> clientsResponse = clientsPage.stream()
                .map(clientMapper::toResponse)
                .collect(Collectors.toList());

        model.addAttribute("clients", clientsResponse);
        model.addAttribute("searchTerm", lastName);
        model.addAttribute(TITLE_ATTR, title);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", clientsPage.getTotalPages());
        model.addAttribute("pageSize", size);
        return CLIENTS_LIST_VIEW;
    }
}