package com.accenture.concept.excuses_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Excusa completa generada combinando fragmentos
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratedExcuse {
    
    private String contexto;
    private String causa;
    private String consecuencia;
    private String recomendacion;
    private Meme meme;
    private Law law;
    private String role;
    private long seed;
}
