package com.accenture.concept.excuses_api.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para memes
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemeDTO {
    
    private Long id;
    private String text;
    private String tags;
    private String role;
    private boolean active;
}
