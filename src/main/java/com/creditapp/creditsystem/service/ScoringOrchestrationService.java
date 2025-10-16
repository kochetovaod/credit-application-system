package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.entity.CreditApplication;

/**
 * Интерфейс сервиса для оркестрации процесса скоринга кредитных заявок.
 * Управляет процессом оценки заявки: смена статусов, вызов скоринга, принятие решения.
 */
public interface ScoringOrchestrationService {

    /**
     * Запуск скоринга заявки, вычисление балла и обновление статуса на одобрен или отклонен.
     * @param applicationId ID заявки
     * @return обновленная заявка с результатом скоринга
     */
    CreditApplication runScoring(Long applicationId);
}