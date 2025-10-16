package com.creditapp.creditsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главный класс запуска приложения кредитной системы.
 * Аннотация @SpringBootApplication объединяет три основных аннотации,
 * что позволяет автоматически конфигурировать Spring Boot приложение.
 */
@SpringBootApplication
public class CreditSystemApplication {

	/**
	 * Главный метод, запускающий Spring Boot приложение.
	 * @param args аргументы командной строки
	 */
	public static void main(String[] args) {
		SpringApplication.run(CreditSystemApplication.class, args);

		System.out.println("=".repeat(50));
		System.out.println("✅ Кредитное приложение ЗАПУЩЕНО!");
		System.out.println("✅ Сервер работает на: http://localhost:8080");
		System.out.println("✅ Проверьте в браузере эту ссылку");
		System.out.println("=".repeat(50));
	}
}
