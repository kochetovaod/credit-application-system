package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.entity.CreditApplication;

/**
 * Интерфейс сервиса для расчета скоринга кредитных заявок.
 * Определяет контракт для вычисления итогового балла на основе активных правил скоринга.
 */
public interface ScoringService {

    /**
     * Рассчитывает скоринг для кредитной заявки.
     * Последовательно применяет активные правила с помощью подходящей стратегии.
     * Итоговый балл ограничивается диапазоном 0..100.
     *
     * @param application кредитная заявка для оценки
     * @return итоговый скоринг (0-100)
     */
    Integer calculateScore(CreditApplication application);
}