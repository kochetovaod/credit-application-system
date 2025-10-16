package com.creditapp.creditsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * Сущность правила скоринга.
 * Описывает название, условие, количество баллов,
 * активность и версию правила.
 */
@Entity
@Table(name = "scoring_rules")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString
public class ScoringRule {

    /**
     * Уникальный идентификатор правила.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название правила скоринга.
     */
    @NotBlank
    @Size(max = 200)
    @Column(name = "rule_name", nullable = false, length = 200)
    private String ruleName;

    /**
     * Описание условия применения правила.
     */
    @NotBlank
    @Size(max = 500)
    @Column(name = "condition_description", nullable = false, length = 500)
    private String conditionDescription;

    /**
     * Количество баллов, присваиваемых при выполнении условия.
     */
    @NotNull
    @Column(nullable = false)
    private Integer points;

    /**
     * Флаг, указывающий активность правила.
     */
    @NotNull
    @Column(nullable = false)
    private Boolean active = true;

    /**
     * Версия для оптимистической блокировки.
     */
    @Version
    private Long version;

    /**
     * Конструктор с обязательными параметрами.
     * Значение active по умолчанию true.
     *
     * @param ruleName название правила
     * @param conditionDescription описание условия
     * @param points количество баллов
     */
    public ScoringRule(String ruleName, String conditionDescription, Integer points) {
        this.ruleName = ruleName;
        this.conditionDescription = conditionDescription;
        this.points = points;
        this.active = true;
    }
}
