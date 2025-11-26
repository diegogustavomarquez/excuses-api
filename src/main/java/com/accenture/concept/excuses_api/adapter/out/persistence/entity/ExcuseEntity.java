package com.accenture.concept.excuses_api.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA para la persistencia en base de datos.
 * Este es un adaptador de salida específico de la tecnología de persistencia.
 */
@Entity
@Table(name = "excuses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExcuseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 500)
    private String text;
    
    @Column(nullable = false)
    private String category;
    
    @Column(nullable = false)
    private boolean active;
}
