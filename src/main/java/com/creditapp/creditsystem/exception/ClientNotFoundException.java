package com.creditapp.creditsystem.exception;

/**
 * Исключение выбрасывается, когда клиент с указанным ID не найден.
 */
public class ClientNotFoundException extends RuntimeException {

    /**
     * Конструктор без параметров.
     */
    public ClientNotFoundException() {
        super();
    }

    /**
     * Конструктор с сообщением об ошибке.
     * @param message описание причины исключения
     */
    public ClientNotFoundException(String message) {
        super(message);
    }

    /**
     * Конструктор с сообщением и причиной исключения.
     * @param message описание причины
     * @param cause исходное исключение
     */
    public ClientNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Конструктор с причиной исключения.
     * @param cause исходное исключение
     */
    public ClientNotFoundException(Throwable cause) {
        super(cause);
    }
}
