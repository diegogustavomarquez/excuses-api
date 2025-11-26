package com.accenture.concept.excuses_api.adapter.out.persistence.repository;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para roles
 */
@Repository
public interface RoleJpaRepository extends JpaRepository<RoleEntity, Long> {
    
    Optional<RoleEntity> findByName(String name);
}
