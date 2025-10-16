package com.creditapp.creditsystem.controller;

import com.creditapp.creditsystem.dto.ClientResponse;
import com.creditapp.creditsystem.dto.CreditApplicationRequest;
import com.creditapp.creditsystem.dto.ApplicationResponse;
import com.creditapp.creditsystem.entity.ApplicationStatus;
import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.exception.CreditApplicationNotFoundException;
import com.creditapp.creditsystem.mapper.ApplicationMapper;
import com.creditapp.creditsystem.service.ApplicationManagementService;
import com.creditapp.creditsystem.service.ApplicationStatisticsService;
import com.creditapp.creditsystem.service.ScoringOrchestrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
 * Контроллер для управления кредитными заявками.
 * Осуществляет создание, просмотр, обновление статуса, запуск скоринга и отображение статистики.
 */
@Controller
@RequestMapping("/applications")
@RequiredArgsConstructor
@Slf4j
public class CreditApplicationController {

    private final ApplicationManagementService applicationManagementService;
    private final ApplicationStatisticsService applicationStatisticsService;
    private final ScoringOrchestrationService scoringOrchestrationService;
    private final ApplicationMapper applicationMapper;
    private static final String APPLICATIONS_LIST_VIEW = "applications/list";
    private static final String APPLICATIONS_FORM_VIEW = "applications/form";
    private static final String APPLICATIONS_VIEW_VIEW = "applications/view";
    private static final String TITLE_ATTR = "title";
    private static final String APPLICATION_REQUEST_ATTR = "applicationRequest";
    private static final String APPLICATION_ATTR = "application";

    /**
     * Отображает список кредитных заявок с поддержкой пагинации.
     */
    @GetMapping
    public String listApplications(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size,
                                   @RequestParam(required = false) ApplicationStatus status,
                                   Model model) {
        Page<CreditApplication> applicationsPage;
        if (status != null) {
            applicationsPage = applicationManagementService.getApplicationsByStatus(status, PageRequest.of(page, size));
        } else {
            applicationsPage = applicationManagementService.getApplicationsPage(PageRequest.of(page, size));
        }

        List<ApplicationResponse> applicationsResponse = applicationsPage.stream()
                .map(applicationMapper::toResponse)
                .collect(Collectors.toList());

        model.addAttribute("applications", applicationsResponse);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", applicationsPage.getTotalPages());
        model.addAttribute("status", status);
        model.addAttribute(TITLE_ATTR, "Список заявок");
        return APPLICATIONS_LIST_VIEW;
    }

    /**
     * Показ формы создания новой заявки.
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute(APPLICATION_REQUEST_ATTR, new CreditApplicationRequest());
        model.addAttribute(TITLE_ATTR, "Новая заявка");
        return APPLICATIONS_FORM_VIEW;
    }

    /**
     * Обработка создания новой заявки с валидацией.
     */
    @PostMapping
    public String createApplication(@Valid @ModelAttribute(APPLICATION_REQUEST_ATTR) CreditApplicationRequest request,
                                    BindingResult bindingResult,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute(TITLE_ATTR, "Новая заявка");
            return APPLICATIONS_FORM_VIEW;
        }
        CreditApplication application = applicationManagementService.createApplication(request);
        redirectAttributes.addFlashAttribute("successMessage", "Заявка успешно создана!");
        return "redirect:/applications/" + application.getId();
    }

    /**
     * Просмотр заявки по ID. Если заявка не найдена — выбрасывается исключение.
     */
    @GetMapping("/{id}")
    public String viewApplication(@PathVariable Long id, Model model) {
        CreditApplication application = applicationManagementService.getApplicationById(id);
        if (application == null) {
            throw new CreditApplicationNotFoundException("Заявка с ID " + id + " не найдена");
        }
        ApplicationResponse applicationResponse = applicationMapper.toResponse(application);
        model.addAttribute(APPLICATION_ATTR, applicationResponse);
        model.addAttribute(TITLE_ATTR, "Заявка #" + application.getId());
        System.out.println(application);
        return APPLICATIONS_VIEW_VIEW;
    }
    /**
     * Форма редактирования заявки.
     */
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        CreditApplication application = applicationManagementService.getApplicationById(id);
        CreditApplicationRequest applicationRequest = new CreditApplicationRequest();
        applicationRequest.setPassportData(application.getClient().getPassportData());
        applicationRequest.setAmount(application.getAmount());

        model.addAttribute(APPLICATION_REQUEST_ATTR, applicationRequest);
        model.addAttribute("application", application);
        model.addAttribute(TITLE_ATTR, "Редактирование заявки #" + id);
        return APPLICATIONS_FORM_VIEW;
    }

    /**
     * Обработка обновления заявки.
     */
    @PostMapping("/{id}")
    public String updateApplication(@PathVariable Long id,
                                    @Valid @ModelAttribute(APPLICATION_REQUEST_ATTR) CreditApplicationRequest request,
                                    BindingResult bindingResult,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute(TITLE_ATTR, "Редактирование заявки #" + id);
            return APPLICATIONS_FORM_VIEW;
        }

        // Обновление заявки (нужно реализовать в сервисе)
        CreditApplication updatedApplication = applicationManagementService.updateApplication(id, request);
        redirectAttributes.addFlashAttribute("successMessage", "Заявка успешно обновлена!");
        return "redirect:/applications/" + updatedApplication.getId();
    }
    /**
     * Запуск процедуры скоринга заявки.
     */
    @PostMapping("/{id}/scoring")
    public String runScoring(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        CreditApplication application = scoringOrchestrationService.runScoring(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "Скоринг завершен! Результат: " + application.getStatus() +
                        " (Скор: " + application.getScore() + ")");
        return "redirect:/applications/" + id;
    }

    /**
     * Обновление статуса заявки.
     */
    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam ApplicationStatus status,
                               RedirectAttributes redirectAttributes) {
        CreditApplication application = applicationManagementService.updateApplicationStatus(id, status);
        redirectAttributes.addFlashAttribute("successMessage", "Статус заявки изменен на: " + status);
        return "redirect:/applications/" + id;
    }

    /**
     * Фильтрация заявок по статусу с пагинацией.
     */
    @GetMapping("/status/{status}")
    public String applicationsByStatus(@PathVariable ApplicationStatus status,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size,
                                       Model model) {
        Page<CreditApplication> applicationsPage = applicationManagementService.getApplicationsByStatus(status, PageRequest.of(page, size));

        List<ApplicationResponse> applicationsResponse = applicationsPage.stream()
                .map(applicationMapper::toResponse)
                .collect(Collectors.toList());

        model.addAttribute("applications", applicationsResponse);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", applicationsPage.getTotalPages());
        model.addAttribute("status", status);
        model.addAttribute(TITLE_ATTR, "Заявки со статусом: " + status);
        return APPLICATIONS_LIST_VIEW;
    }

    /**
     * Отображение статистики по кредитным заявкам.
     */
    @GetMapping("/statistics")
    public String showStatistics(Model model) {
        String statistics = applicationStatisticsService.getStatistics();
        model.addAttribute("statistics", statistics);
        model.addAttribute(TITLE_ATTR, "Статистика заявок");
        return "applications/statistics";
    }

    /**
     * Конвертирует CreditApplication entity в ApplicationResponse DTO.
     */


    private static ClientResponse getClientResponse(CreditApplication application) {
        ClientResponse clientResponse = new ClientResponse();
        clientResponse.setId(application.getClient().getId());
        clientResponse.setFirstName(application.getClient().getFirstName());
        clientResponse.setLastName(application.getClient().getLastName());
        clientResponse.setPassportData(application.getClient().getPassportData());
        clientResponse.setPhoneNumber(application.getClient().getPhoneNumber());
        clientResponse.setEmail(application.getClient().getEmail());
        if (application.getClient().getBirthDate() != null) {
            clientResponse.setBirthDate(application.getClient().getBirthDate().toString());
        }
        if (application.getClient().getAge() != null) {
            clientResponse.setAge(application.getClient().getAge().toString());
        }
        return clientResponse;
    }
}