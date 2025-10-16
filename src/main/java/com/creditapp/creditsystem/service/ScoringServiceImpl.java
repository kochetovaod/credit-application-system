package com.creditapp.creditsystem.service;

import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.entity.ScoringRule;
import com.creditapp.creditsystem.repository.ScoringRuleRepository;
import com.creditapp.creditsystem.scoring.strategy.RuleEvaluator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Реализация сервиса, отвечающего за расчет скоринга кредитных заявок.
 * Вычисляет итоговый балл на основе активных правил скоринга и соответствующих стратегий оценки.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ScoringServiceImpl implements ScoringService {

    private final ScoringRuleRepository scoringRuleRepository;
    private final List<RuleEvaluator> ruleEvaluators;

    /**
     * Рассчитывает скоринг для кредитной заявки.
     * Последовательно применяет активные правила с помощью подходящей стратегии.
     * Итоговый балл ограничивается диапазоном 0..100.
     *
     * @param application кредитная заявка для оценки
     * @return итоговый скоринг (0-100)
     */
    @Override
    public Integer calculateScore(CreditApplication application) {
        log.info("Расчет скоринга для заявки: {}", application.getId());

        int totalScore = 0;
        // Загружаем активные правила ограниченно (например, первыми 50)
        List<ScoringRule> activeRules = scoringRuleRepository.findByActiveTrue(PageRequest.of(0, 50)).getContent();

        for (ScoringRule rule : activeRules) {
            int rulePoints = 0;
            for (RuleEvaluator evaluator : ruleEvaluators) {
                if (evaluator.supports(rule)) {
                    rulePoints = evaluator.evaluate(rule, application);
                    break; // применяем первое подходящее правило
                }
            }
            totalScore += rulePoints;
            log.info("Правило '{}': +{} баллов", rule.getRuleName(), rulePoints);
        }

        // Ограничиваем итоговый скоринг в диапазоне 0..100
        totalScore = Math.max(0, Math.min(100, totalScore));

        log.info("Итоговый скор: {}", totalScore);
        return totalScore;
    }
}