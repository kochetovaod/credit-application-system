package com.creditapp.creditsystem.scoring.strategy;

import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.entity.ScoringRule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Реализация RuleEvaluator для оценки кредитной заявки по сумме заявки.
 * Стратегия начисляет баллы в зависимости от диапазона суммы.
 */
@Component
public class AmountRuleEvaluator implements RuleEvaluator {

    private static final String RULE_NAME = "сумма заявки";

    private static final BigDecimal LOWER_BOUND = new BigDecimal("100000");
    private static final BigDecimal UPPER_BOUND = new BigDecimal("500000");

    /**
     * Проверяет, поддерживается ли данное правило оценкой суммы заявки.
     *
     * @param rule Правило скоринга
     * @return true, если название правила содержит "сумма заявки"
     */
    @Override
    public boolean supports(ScoringRule rule) {
        String name = rule.getRuleName().toLowerCase();
        return name.contains(RULE_NAME);
    }

    /**
     * Оценивает кредитную заявку на основе суммы.
     * Баллы начисляются в зависимости от условия суммового диапазона,
     * указанного в описании условия правила.
     *
     * @param rule Правило скоринга с условием и баллами
     * @param application Кредитная заявка с суммой
     * @return Количество начисленных баллов
     */
    @Override
    public int evaluate(ScoringRule rule, CreditApplication application) {
        BigDecimal amount = application.getAmount();
        if (amount == null) {
            return 0;
        }
        String condition = rule.getConditionDescription().toLowerCase();

        if (condition.contains("> 500000") && amount.compareTo(UPPER_BOUND) > 0) {
            return rule.getPoints();
        }
        if (condition.contains("между 100000 и 500000") &&
                amount.compareTo(LOWER_BOUND) > 0 &&
                amount.compareTo(UPPER_BOUND) <= 0) {
            return rule.getPoints();
        }
        if (condition.contains("< 100000") && amount.compareTo(LOWER_BOUND) <= 0) {
            return rule.getPoints();
        }

        return 0;
    }
}
