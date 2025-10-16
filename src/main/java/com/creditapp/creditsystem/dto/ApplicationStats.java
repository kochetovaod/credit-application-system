package com.creditapp.creditsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationStats {
    private Long total;
    private Long approved;
    private Long pending;
    private Long rejected;
}