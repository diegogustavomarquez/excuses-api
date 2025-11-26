package com.accenture.concept.excuses_api.adapter.out.persistence.adapter;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.RoleEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.RoleJpaRepository;
import com.accenture.concept.excuses_api.domain.model.Role;
import com.accenture.concept.excuses_api.domain.port.RoleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia para roles
 */
@Component
@RequiredArgsConstructor
public class RolePersistenceAdapter implements RoleRepositoryPort {
    
    private final RoleJpaRepository repository;
    
    @Override
    public Role save(Role role) {
        RoleEntity entity = mapToEntity(role);
        RoleEntity saved = repository.save(entity);
        return mapToDomain(saved);
    }
    
    @Override
    public Optional<Role> findById(Long id) {
        return repository.findById(id).map(this::mapToDomain);
    }
    
    @Override
    public List<Role> findAll() {
        return repository.findAll().stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
    
    @Override
    public Optional<Role> findByName(String name) {
        return repository.findByName(name).map(this::mapToDomain);
    }
    
    private RoleEntity mapToEntity(Role role) {
        RoleEntity entity = new RoleEntity();
        entity.setId(role.getId());
        entity.setName(role.getName());
        entity.setDescription(role.getDescription());
        return entity;
    }
    
    private Role mapToDomain(RoleEntity entity) {
        return new Role(
                entity.getId(),
                entity.getName(),
                entity.getDescription()
        );
    }
}
