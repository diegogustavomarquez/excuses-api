package com.accenture.concept.excuses_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Ley o axioma tech para justificar excusas
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Law {
    
    private Long id;
    private String source;
    private String text;
    private String tags;
    private String role;
    private boolean active;
}
