package com.accenture.concept.excuses_api.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object para transportar datos de excusas entre capas.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExcuseDTO {
    
    private Long id;
    private String text;
    private String category;
    private boolean active;
}
