package com.creditapp.creditsystem.scoring.strategy;

import com.creditapp.creditsystem.entity.CreditApplication;
import com.creditapp.creditsystem.entity.ScoringRule;
import org.springframework.stereotype.Component;

/**
 * Реализация RuleEvaluator для оценки кредитной заявки
 * с учетом количества предыдущих кредитов клиента.
 */
@Component
public class PreviousLoansRuleEvaluator implements RuleEvaluator {

    private static final String RULE_NAME_KEYWORD = "кредит";
    private static final String FIRST_LOAN_CONDITION = "первый кредит";
    private static final String SECOND_OR_MORE_LOAN_CONDITION = "второй и более кредит";

    /**
     * Проверяет, поддерживается ли данное правило на основе ключевого слова "кредит".
     *
     * @param rule Правило скоринга
     * @return true, если название правила содержит "кредит"
     */
    @Override
    public boolean supports(ScoringRule rule) {
        String name = rule.getRuleName().toLowerCase();
        return name.contains(RULE_NAME_KEYWORD);
    }

    /**
     * Оценивает кредитную заявку в зависимости от того,
     * является ли этот кредит первым для клиента или нет.
     *
     * @param rule Правило скоринга с описанием условия и баллами
     * @param application Кредитная заявка с информацией о предыдущих заявках клиента
     * @return Количество начисленных баллов
     */
    @Override
    public int evaluate(ScoringRule rule, CreditApplication application) {
        long previousApplicationsCount = application.getClient().getApplications().stream()
                .filter(app -> app.getCreationDate().isBefore(application.getCreationDate()))
                .count();
        String condition = rule.getConditionDescription().toLowerCase();

        if (condition.contains(FIRST_LOAN_CONDITION) && previousApplicationsCount == 0) {
            return rule.getPoints();
        }
        if (condition.contains(SECOND_OR_MORE_LOAN_CONDITION) && previousApplicationsCount > 0) {
            return rule.getPoints();
        }
        return 0;
    }
}
