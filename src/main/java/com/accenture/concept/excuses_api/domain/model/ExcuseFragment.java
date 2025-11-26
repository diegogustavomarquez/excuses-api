package com.accenture.concept.excuses_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Fragmento de excusa: contexto, causa, consecuencia o recomendación
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExcuseFragment {
    
    private Long id;
    private String contexto;
    private String causa;
    private String consecuencia;
    private String recomendacion;
    private String role;
    private boolean active;
}
