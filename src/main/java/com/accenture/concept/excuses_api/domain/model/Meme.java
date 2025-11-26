package com.accenture.concept.excuses_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Meme tech para enriquecer las excusas
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Meme {
    
    private Long id;
    private String text;
    private String tags;
    private String role;
    private boolean active;
}
