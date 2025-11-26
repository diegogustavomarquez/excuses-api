package com.accenture.concept.excuses_api.adapter.out.persistence.repository;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.LawEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repositorio Spring Data JPA para leyes
 */
@Repository
public interface LawJpaRepository extends JpaRepository<LawEntity, Long> {
    
    List<LawEntity> findByRole(String role);
    
    List<LawEntity> findByActive(boolean active);
}
