package com.creditapp.creditsystem.scoring.strategy;

import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.entity.ScoringRule;

/**
 * Интерфейс стратегии для оценки конкретного скорингового правила.
 * Каждая реализация данного интерфейса отвечает за логику оценки одного типа правила.
 */
public interface RuleEvaluator {

    /**
     * Проверяет, поддерживается ли данная стратегия указанным скоринговым правилом.
     * Это позволяет использовать разные стратегии для разных правил.
     *
     * @param rule Правило скоринга, которое нужно проверить
     * @return true, если стратегия способна оценить данное правило, иначе false
     */
    boolean supports(ScoringRule rule);

    /**
     * Выполняет оценку кредитной заявки по заданному правилу и возвращает начисленные баллы.
     * Реализация должна содержать конкретные критерии оценки.
     *
     * @param rule Правило скоринга, по которому производится оценка
     * @param application Кредитная заявка, которая оценивается
     * @return Количество баллов, начисленных по правилу
     */
    int evaluate(ScoringRule rule, CreditApplication application);
}
