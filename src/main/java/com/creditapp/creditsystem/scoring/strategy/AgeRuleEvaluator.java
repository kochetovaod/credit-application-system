package com.creditapp.creditsystem.scoring.strategy;

import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.entity.ScoringRule;
import org.springframework.stereotype.Component;

/**
 * Реализация RuleEvaluator для оценки кредитных заявок по правилу, основанному на возрасте клиента.
 */
@Component
public class AgeRuleEvaluator implements RuleEvaluator {

    private static final String RULE_NAME_RU = "возраст";
    private static final String RULE_NAME_EN = "age";

    /**
     * Проверяет, поддерживается ли правило, связанное с возрастом.
     *
     * @param rule Правило скоринга для проверки поддержки
     * @return true, если название правила содержит "возраст" или "age"
     */
    @Override
    public boolean supports(ScoringRule rule) {
        String name = rule.getRuleName().toLowerCase();
        return name.contains(RULE_NAME_RU) || name.contains(RULE_NAME_EN);
    }

    /**
     * Оценивает кредитную заявку на основе возраста клиента.
     * Возраст от 31 до 50 лет дает полные баллы.
     * Возраст от 25 до 30 лет (включительно) дает половину баллов.
     * Во всех других случаях баллы не начисляются.
     *
     * @param rule Правило скоринга
     * @param application Кредитная заявка с информацией о клиенте
     * @return Количество начисленных баллов
     */
    @Override
    public int evaluate(ScoringRule rule, CreditApplication application) {
        Integer age = application.getClient().getAge();
        if (age == null) {
            return 0;
        }
        if (age >= 31 && age <= 50) {
            return rule.getPoints();
        } else if (age >= 25 && age < 31) {
            return rule.getPoints() / 2;
        } else {
            return 0;
        }
    }
}
