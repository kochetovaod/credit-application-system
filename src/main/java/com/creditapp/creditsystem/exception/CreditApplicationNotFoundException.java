package com.creditapp.creditsystem.exception;

/**
 * Исключение, выбрасываемое при отсутствии кредитной заявки.
 * Используется для явного указания, что заявка не найдена.
 */
public class CreditApplicationNotFoundException extends RuntimeException {

    /**
     * Конструктор без параметров.
     */
    public CreditApplicationNotFoundException() {
        super();
    }

    /**
     * Конструктор с сообщением.
     * @param message описание ошибки
     */
    public CreditApplicationNotFoundException(String message) {
        super(message);
    }

    /**
     * Конструктор с сообщением и причиной.
     * @param message описание ошибки
     * @param cause причина исключения
     */
    public CreditApplicationNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Конструктор с причиной.
     * @param cause причина исключения
     */
    public CreditApplicationNotFoundException(Throwable cause) {
        super(cause);
    }
}
