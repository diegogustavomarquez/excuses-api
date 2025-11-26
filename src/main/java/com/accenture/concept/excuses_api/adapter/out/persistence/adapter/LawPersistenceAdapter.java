package com.accenture.concept.excuses_api.adapter.out.persistence.adapter;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.LawEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.LawJpaRepository;
import com.accenture.concept.excuses_api.domain.model.Law;
import com.accenture.concept.excuses_api.domain.port.LawRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia para leyes/axiomas
 */
@Component
@RequiredArgsConstructor
public class LawPersistenceAdapter implements LawRepositoryPort {
    
    private final LawJpaRepository repository;
    
    @Override
    public Law save(Law law) {
        LawEntity entity = mapToEntity(law);
        LawEntity saved = repository.save(entity);
        return mapToDomain(saved);
    }
    
    @Override
    public Optional<Law> findById(Long id) {
        return repository.findById(id).map(this::mapToDomain);
    }
    
    @Override
    public List<Law> findAll() {
        return repository.findAll().stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
    
    @Override
    public List<Law> findByRole(String role) {
        return repository.findByRole(role).stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    private LawEntity mapToEntity(Law law) {
        LawEntity entity = new LawEntity();
        entity.setId(law.getId());
        entity.setSource(law.getSource());
        entity.setText(law.getText());
        entity.setTags(law.getTags());
        entity.setRole(law.getRole());
        entity.setActive(law.isActive());
        return entity;
    }
    
    private Law mapToDomain(LawEntity entity) {
        return new Law(
                entity.getId(),
                entity.getSource(),
                entity.getText(),
                entity.getTags(),
                entity.getRole(),
                entity.isActive()
        );
    }
}
