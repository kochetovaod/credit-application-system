package com.creditapp.creditsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO для передачи данных клиента при запросах.
 * Содержит валидацию полей для обеспечения корректности данных.
 */
@Getter
@Setter
@NoArgsConstructor
public class ClientRequest {

    /**
     * ID клиента (для операций обновления)
     */
    private Long id;

    /**
     * Имя клиента.
     * Обязательное поле, максимум 100 символов.
     */
    @NotBlank(message = "Имя обязательно")
    @Size(max = 100, message = "Имя не должно превышать 100 символов")
    private String firstName;

    /**
     * Фамилия клиента.
     * Обязательное поле, максимум 100 символов.
     */
    @NotBlank(message = "Фамилия обязательна")
    @Size(max = 100, message = "Фамилия не должна превышать 100 символов")
    private String lastName;

    /**
     * Дата рождения клиента.
     * Необязательное поле.
     */
    private LocalDate birthDate;

    /**
     * Паспортные данные клиента.
     * Обязательное поле, максимум 20 символов.
     * Допустимы только заглавные буквы и цифры.
     */
    @NotBlank(message = "Паспортные данные обязательны")
    @Size(max = 20, message = "Паспортные данные не должны превышать 20 символов")
    @Pattern(regexp = "[A-Z0-9]+", message = "Паспортные данные должны содержать только заглавные буквы и цифры")
    private String passportData;

    /**
     * Номер телефона клиента.
     * Необязательное поле, максимум 15 символов.
     */
    @Size(max = 15, message = "Телефон не должен превышать 15 символов")
    private String phoneNumber;

    /**
     * Email клиента.
     * Необязательное поле, должен быть валидным email и максимум 100 символов.
     */
    @Email(message = "Некорректный формат e-mail")
    @Size(max = 100, message = "Email не должен превышать 100 символов")
    private String email;
}