package com.creditapp.creditsystem.dto;

import lombok.*;

/**
 * DTO для возврата данных клиента в ответах.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String passportData;
    private String phoneNumber;
    private String email;
    private String birthDate;
    private String age;
}