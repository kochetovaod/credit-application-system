package com.creditapp.creditsystem.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

/**
 * Глобальный обработчик исключений, обеспечивающий централизованную обработку ошибок в приложении.
 * Позволяет унифицировать ответы на различные исключительные ситуации и логировать ошибки.
 */
@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * Обработка ошибок валидации аргументов методов контроллеров.
     * Формирует ответ с детальным списком ошибок валидации.
     *
     * @param ex исключение валидации аргументов
     * @return ResponseEntity с кодом 400 Bad Request и деталями ошибок
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.toList());

        return ResponseEntity.badRequest()
                .body(Map.of("error", "Ошибки валидации", "details", errors));
    }

    /**
     * Обработка исключения ClientNotFoundException.
     * Возвращает ответ с кодом 404 Not Found и сообщением об ошибке.
     *
     * @param ex исключение ClientNotFoundException
     * @return ResponseEntity с кодом 404 и сообщением об ошибке
     */
    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleClientNotFound(ClientNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }

    /**
     * Обработка исключения ClientAlreadyExistsException.
     * Возвращает ответ с кодом 409 Conflict и сообщением об ошибке.
     *
     * @param ex исключение ClientAlreadyExistsException
     * @return ResponseEntity с кодом 409 и сообщением об ошибке
     */
    @ExceptionHandler(ClientAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleClientAlreadyExists(ClientAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("error", ex.getMessage()));
    }

    /**
     * Общая обработка неожиданных исключений.
     * Логирует ошибку и возвращает ответ с кодом 500 Internal Server Error.
     *
     * @param ex любое непойманное исключение
     * @return ResponseEntity с кодом 500 и общим сообщением об ошибке
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneralException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Внутренняя ошибка сервера. Попробуйте позже."));
    }
}
