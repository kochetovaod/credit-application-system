package com.creditapp.creditsystem.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO для запроса создания кредитной заявки.
 * Содержит паспортные данные клиента и сумму кредита.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreditApplicationRequest {

    /**
     * Паспортные данные клиента.
     * Обязательное поле.
     */
    @NotBlank(message = "Паспортные данные обязательны")
    private String passportData;

    /**
     * Сумма кредита.
     * Обязательно, должна быть больше или равна 0.01.
     */
    @NotNull(message = "Сумма обязательна")
    @DecimalMin(value = "0.01", message = "Сумма должна быть положительной")
    private BigDecimal amount;

    /**
     * Переопределённый toString для удобства логирования.
     * @return строковое представление объекта
     */
    @Override
    public String toString() {
        return "CreditApplicationRequest{" +
                "passportData='" + passportData + '\'' +
                ", amount=" + amount +
                '}';
    }
}
