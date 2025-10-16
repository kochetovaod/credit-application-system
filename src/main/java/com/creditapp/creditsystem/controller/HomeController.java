package com.creditapp.creditsystem.controller;

import com.creditapp.creditsystem.dto.DashboardStatistics;
import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.service.ApplicationManagementService;
import com.creditapp.creditsystem.service.ApplicationStatisticsService;
import com.creditapp.creditsystem.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Контроллер для главной страницы и панели управления (дашборда).
 * Обеспечивает передачу статистики и списка последних заявок в модель для представления.
 */
@Controller
@RequiredArgsConstructor
@Slf4j
public class HomeController {

    private final ClientService clientService;
    private final ApplicationManagementService applicationManagementService;
    private final ApplicationStatisticsService applicationStatisticsService;


    /**
     * Отображение панели управления с основной статистикой:
     * общее число клиентов, заявок, число одобренных и новых заявок,
     * а также последние пять заявок.
     *
     * @param model модель данных для представления
     * @return имя шаблона дашборда
     */
    @GetMapping("/")
    public String home(Model model) {

        long totalClients = clientService.countClients();
        DashboardStatistics statistics = applicationStatisticsService.getDashboardStatistics();
        List<CreditApplication> recentApplications = applicationStatisticsService.findRecentApplications(5);

        model.addAttribute("title", "Панель управления");
        model.addAttribute("totalClients", totalClients);
        model.addAttribute("totalApplications", statistics.getTotalApplications());
        model.addAttribute("approvedApplications", statistics.getApprovedApplications());
        model.addAttribute("newApplications", statistics.getNewApplications());
        model.addAttribute("recentApplications", recentApplications);

        return "dashboard";
    }
}