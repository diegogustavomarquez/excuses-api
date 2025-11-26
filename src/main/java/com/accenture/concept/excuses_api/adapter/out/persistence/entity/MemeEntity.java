package com.accenture.concept.excuses_api.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA para memes
 */
@Entity
@Table(name = "memes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemeEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 1000)
    private String text;
    
    @Column(length = 500)
    private String tags;
    
    @Column(nullable = false)
    private String role;
    
    @Column(nullable = false)
    private boolean active = true;
}
