package com.accenture.concept.excuses_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad de dominio para representar una excusa.
 * Esta clase es el corazón del negocio en la arquitectura hexagonal.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Excuse {
    
    private Long id;
    private String text;
    private String category;
    private boolean active;
    
}
