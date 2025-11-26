package com.accenture.concept.excuses_api.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para leyes/axiomas
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LawDTO {
    
    private Long id;
    private String source;
    private String text;
    private String tags;
    private String role;
    private boolean active;
}
