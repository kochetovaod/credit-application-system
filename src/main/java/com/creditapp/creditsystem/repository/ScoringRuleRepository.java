package com.creditapp.creditsystem.repository;

import com.creditapp.creditsystem.entity.ScoringRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * Репозиторий для работы с сущностью ScoringRule.
 * Предоставляет стандартные CRUD операции, методы поиска с пагинацией и поддержку спецификаций.
 */
@Repository
public interface ScoringRuleRepository extends JpaRepository<ScoringRule, Long>, JpaSpecificationExecutor<ScoringRule> {

    /**
     * Получение пагинированного списка активных правил скоринга.
     * @param pageable параметры пагинации и сортировки
     * @return страница активных правил
     */
    Page<ScoringRule> findByActiveTrue(Pageable pageable);

    /**
     * Поиск правил по части имени правила без учёта регистра с пагинацией.
     * @param ruleName часть имени правила для поиска
     * @param pageable параметры пагинации и сортировки
     * @return страница правил, удовлетворяющих условию
     */
    Page<ScoringRule> findByRuleNameContainingIgnoreCase(String ruleName, Pageable pageable);

    /**
     * Поиск правил с количеством баллов, большим или равным указанному значению, с пагинацией.
     * @param minPoints минимальное количество баллов
     * @param pageable параметры пагинации и сортировки
     * @return страница правил с баллами >= minPoints
     */
    Page<ScoringRule> findByPointsGreaterThanEqual(Integer minPoints, Pageable pageable);
}
