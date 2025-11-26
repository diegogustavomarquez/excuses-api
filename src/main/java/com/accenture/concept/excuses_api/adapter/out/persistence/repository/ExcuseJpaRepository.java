package com.accenture.concept.excuses_api.adapter.out.persistence.repository;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.ExcuseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Interfaz del repositorio Spring Data JPA.
 * Proporciona métodos CRUD básicos y consultas personalizadas.
 */
@Repository
public interface ExcuseJpaRepository extends JpaRepository<ExcuseEntity, Long> {
    
    List<ExcuseEntity> findByCategory(String category);
}
