package com.creditapp.creditsystem.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

/**
 * Сущность клиента, хранящая персональные данные и связанные кредитные заявки.
 * Реализует управление связью один-ко-многим с кредитными заявками,
 * а также вычисление возраста по дате рождения.
 */
@Getter
@Setter
@ToString(exclude = "applications")
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "clients")
public class Client {

    /** Уникальный идентификатор клиента */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Имя клиента */
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    /** Фамилия клиента */
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    /** Дата рождения клиента */
    @Column(name = "birth_date")
    private LocalDate birthDate;

    /** Уникальные паспортные данные клиента */
    @Column(name = "passport_data", nullable = false, unique = true, length = 20)
    private String passportData;

    /** Телефонный номер клиента */
    @Column(name = "phone_number", length = 15)
    private String phoneNumber;

    /** Email клиента */
    @Column(length = 100)
    private String email;

    /** Дата создания записи клиента, устанавливается автоматически */
    @CreatedDate
    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    /** Версия для оптимистической блокировки */
    @Version
    private Long version;

    /** Список связанных кредитных заявок */
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CreditApplication> applications = new ArrayList<>();

    /**
     * Конструктор с обязательными полями.
     *
     * @param firstName имя клиента
     * @param lastName фамилия клиента
     * @param passportData паспортные данные клиента
     */
    public Client(String firstName, String lastName, String passportData) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.passportData = passportData;
        this.applications = new ArrayList<>();
    }

    /**
     * Добавляет кредитную заявку к клиенту,
     * устанавливая двунаправленную связь.
     *
     * @param application кредитная заявка для добавления
     */
    public void addApplication(CreditApplication application) {
        if (application == null || applications.contains(application)) {
            return;
        }
        applications.add(application);
        application.setClient(this);
    }

    /**
     * Удаляет кредитную заявку из списка клиента,
     * обрывая связь с заявкой.
     *
     * @param application кредитная заявка для удаления
     */
    public void removeApplication(CreditApplication application) {
        if (application == null) {
            return;
        }
        applications.remove(application);
        application.setClient(null);
    }

    /**
     * Вычисляет текущий возраст клиента по дате рождения.
     *
     * @return возраст в годах или null, если дата рождения отсутствует
     */
    public Integer getAge() {
        if (birthDate == null) {
            return null;
        }
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}
