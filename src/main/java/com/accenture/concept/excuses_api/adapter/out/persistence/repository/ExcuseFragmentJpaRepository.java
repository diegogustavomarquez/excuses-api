package com.accenture.concept.excuses_api.adapter.out.persistence.repository;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.ExcuseFragmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repositorio Spring Data JPA para fragmentos de excusa
 */
@Repository
public interface ExcuseFragmentJpaRepository extends JpaRepository<ExcuseFragmentEntity, Long> {
    
    List<ExcuseFragmentEntity> findByRole(String role);
    
    List<ExcuseFragmentEntity> findByActive(boolean active);
}
