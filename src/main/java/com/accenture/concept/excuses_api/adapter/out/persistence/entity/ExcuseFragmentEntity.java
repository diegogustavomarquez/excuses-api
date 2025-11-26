package com.accenture.concept.excuses_api.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA para fragmentos de excusa
 */
@Entity
@Table(name = "excuse_fragments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExcuseFragmentEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 500)
    private String contexto;
    
    @Column(nullable = false, length = 500)
    private String causa;
    
    @Column(nullable = false, length = 500)
    private String consecuencia;
    
    @Column(nullable = false, length = 500)
    private String recomendacion;
    
    @Column(nullable = false)
    private String role;
    
    @Column(nullable = false)
    private boolean active = true;
}
