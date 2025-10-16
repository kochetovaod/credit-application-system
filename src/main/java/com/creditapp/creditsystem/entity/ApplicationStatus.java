package com.creditapp.creditsystem.entity;

/**
 * Статусы кредитной заявки, представляющие этапы её обработки.
 */
public enum ApplicationStatus {

    /**
     * Новая заявка, только созданная.
     */
    NEW,

    /**
     * Заявка на этапе скоринга (оценки кредитного риска).
     */
    SCORING,

    /**
     * Заявка одобрена.
     */
    APPROVED,

    /**
     * Заявка отклонена.
     */
    REJECTED
}



