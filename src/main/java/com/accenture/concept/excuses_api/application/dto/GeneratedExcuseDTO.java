package com.accenture.concept.excuses_api.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para excusas generadas
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratedExcuseDTO {
    
    private String contexto;
    private String causa;
    private String consecuencia;
    private String recomendacion;
    private MemeDTO meme;
    private LawDTO law;
    private String role;
    private long seed;
}
