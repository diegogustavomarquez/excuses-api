package com.accenture.concept.excuses_api.adapter.out.persistence.repository;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.MemeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repositorio Spring Data JPA para memes
 */
@Repository
public interface MemeJpaRepository extends JpaRepository<MemeEntity, Long> {
    
    List<MemeEntity> findByRole(String role);
    
    List<MemeEntity> findByActive(boolean active);
}
