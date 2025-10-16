package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.entity.ApplicationStatus;
import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.exception.CreditApplicationNotFoundException;
import com.creditapp.creditsystem.repository.CreditApplicationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Реализация сервиса для оркестрации процесса скоринга кредитных заявок.
 * Управляет процессом оценки заявки: смена статусов, вызов скоринга, принятие решения.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ScoringOrchestrationServiceImpl implements ScoringOrchestrationService {

    private final CreditApplicationRepository creditApplicationRepository;
    private final ScoringService scoringService;

    /**
     * Запуск скоринга заявки, вычисление балла и обновление статуса на одобрен или отклонен.
     * @param applicationId ID заявки
     * @return обновленная заявка с результатом скоринга
     */
    @Override
    @Transactional
    public CreditApplication runScoring(Long applicationId) {
        log.info("Запуск скоринга для заявки: {}", applicationId);

        // Получаем заявку и устанавливаем статус SCORING
        CreditApplication application = creditApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new CreditApplicationNotFoundException("Заявка с ID " + applicationId + " не найдена"));

        application.setStatus(ApplicationStatus.SCORING);
        CreditApplication savedApplication = creditApplicationRepository.save(application);

        // Вычисляем скоринговый балл
        Integer score = scoringService.calculateScore(savedApplication);
        savedApplication.setScore(score);

        // Принимаем решение на основе балла
        ApplicationStatus resultStatus = (score != null && score >= 60) ? ApplicationStatus.APPROVED : ApplicationStatus.REJECTED;
        savedApplication.setStatus(resultStatus);

        if (resultStatus == ApplicationStatus.APPROVED) {
            log.info("Заявка {} одобрена! Скоринг: {}", applicationId, score);
        } else {
            log.info("Заявка {} отклонена! Скоринг: {}", applicationId, score);
        }

        return creditApplicationRepository.save(savedApplication);
    }
}