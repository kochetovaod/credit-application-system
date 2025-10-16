package com.creditapp.creditsystem.exception;

/**
 * Исключение выбрасывается при попытке создания клиента с уже существующими паспортными данными.
 */
public class ClientAlreadyExistsException extends RuntimeException {

    /**
     * Конструктор без параметров.
     */
    public ClientAlreadyExistsException() {
        super();
    }

    /**
     * Конструктор с сообщением.
     * @param message описание ошибки
     */
    public ClientAlreadyExistsException(String message) {
        super(message);
    }

    /**
     * Конструктор с сообщением и причиной.
     * @param message описание ошибки
     * @param cause причина исключения
     */
    public ClientAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Конструктор с причиной.
     * @param cause причина исключения
     */
    public ClientAlreadyExistsException(Throwable cause) {
        super(cause);
    }
}
