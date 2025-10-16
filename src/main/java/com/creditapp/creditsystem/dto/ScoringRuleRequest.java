package com.creditapp.creditsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

/**
 * DTO для запроса создания или обновления правила скоринга.
 * Содержит данные, необходимые для определения правила: имя, условие, баллы и статус.
 */
@Getter
@Setter
@NoArgsConstructor
public class ScoringRuleRequest {

    /**
     * Название правила скоринга.
     * Обязательное поле, не более 200 символов.
     */
    @NotBlank(message = "Название правила обязательно")
    @Size(max = 200, message = "Название не должно превышать 200 символов")
    private String ruleName;

    /**
     * Описание условия применения правила.
     * Обязательное поле, не более 500 символов.
     */
    @NotBlank(message = "Описание условия обязательно")
    @Size(max = 500, message = "Описание не должно превышать 500 символов")
    private String conditionDescription;

    /**
     * Количество баллов, начисляемых при выполнении условия.
     * Обязательное поле.
     */
    @NotNull(message = "Количество баллов обязательно")
    private Integer points;

    /**
     * Флаг активности правила.
     * При отсутствии значения по умолчанию считается активным (true).
     */
    private Boolean active = true;
}
