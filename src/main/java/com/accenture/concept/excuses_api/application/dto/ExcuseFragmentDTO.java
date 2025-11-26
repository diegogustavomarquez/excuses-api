package com.accenture.concept.excuses_api.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para fragmentos de excusa
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExcuseFragmentDTO {
    
    private Long id;
    private String contexto;
    private String causa;
    private String consecuencia;
    private String recomendacion;
    private String role;
    private boolean active;
}
