package com.creditapp.creditsystem.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Сущность кредитной заявки с информацией о клиенте, сумме, статусе и скоринге.
 */
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "credit_applications")
@Getter
@Setter
@ToString
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class CreditApplication {

    /** Уникальный идентификатор заявки */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Клиент, связанный с заявкой */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    /** Сумма кредита */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    /** Статус заявки, по умолчанию NEW */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ApplicationStatus status = ApplicationStatus.NEW;

    /** Дата и время создания заявки */
    @CreatedDate
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;

    /** Дата и время принятия решения */
    @Column(name = "decision_date")
    private LocalDateTime decisionDate;

    /** Скоринговый балл кредитной заявки */
    private Integer score;

    /** Версия для оптимистической блокировки */
    @Version
    private Long version;

    /**
     * Конструктор для создания заявки с клиентом и суммой.
     * @param client клиент, сделавший заявку
     * @param amount сумма кредитной заявки
     */
    public CreditApplication(Client client, BigDecimal amount) {
        this.client = client;
        this.amount = amount;
        this.status = ApplicationStatus.NEW;
    }

    /**
     * Устанавливает статус заявки.
     * Автоматически выставляет дату решения, если статус определяется как одобренный или отклонённый.
     * @param status новый статус заявки
     */
    public void setStatus(ApplicationStatus status) {
        this.status = status;
        if ((status == ApplicationStatus.APPROVED || status == ApplicationStatus.REJECTED) && this.decisionDate == null) {
            this.decisionDate = LocalDateTime.now();
        }
    }

    /** Проверяет, что заявка новая */
    public boolean isNew() {
        return status == ApplicationStatus.NEW;
    }

    /** Проверяет, что заявка одобрена */
    public boolean isApproved() {
        return status == ApplicationStatus.APPROVED;
    }

    /** Проверяет, что заявка отклонена */
    public boolean isRejected() {
        return status == ApplicationStatus.REJECTED;
    }
}
