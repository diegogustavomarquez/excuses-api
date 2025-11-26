package com.accenture.concept.excuses_api.adapter.out.persistence.adapter;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.ExcuseFragmentEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.ExcuseFragmentJpaRepository;
import com.accenture.concept.excuses_api.domain.model.ExcuseFragment;
import com.accenture.concept.excuses_api.domain.port.ExcuseFragmentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia para fragmentos de excusa
 */
@Component
@RequiredArgsConstructor
public class ExcuseFragmentPersistenceAdapter implements ExcuseFragmentRepositoryPort {
    
    private final ExcuseFragmentJpaRepository repository;
    
    @Override
    public ExcuseFragment save(ExcuseFragment fragment) {
        ExcuseFragmentEntity entity = mapToEntity(fragment);
        ExcuseFragmentEntity saved = repository.save(entity);
        return mapToDomain(saved);
    }
    
    @Override
    public Optional<ExcuseFragment> findById(Long id) {
        return repository.findById(id).map(this::mapToDomain);
    }
    
    @Override
    public List<ExcuseFragment> findAll() {
        return repository.findAll().stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
    
    @Override
    public List<ExcuseFragment> findByRole(String role) {
        return repository.findByRole(role).stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    private ExcuseFragmentEntity mapToEntity(ExcuseFragment fragment) {
        ExcuseFragmentEntity entity = new ExcuseFragmentEntity();
        entity.setId(fragment.getId());
        entity.setContexto(fragment.getContexto());
        entity.setCausa(fragment.getCausa());
        entity.setConsecuencia(fragment.getConsecuencia());
        entity.setRecomendacion(fragment.getRecomendacion());
        entity.setRole(fragment.getRole());
        entity.setActive(fragment.isActive());
        return entity;
    }
    
    private ExcuseFragment mapToDomain(ExcuseFragmentEntity entity) {
        return new ExcuseFragment(
                entity.getId(),
                entity.getContexto(),
                entity.getCausa(),
                entity.getConsecuencia(),
                entity.getRecomendacion(),
                entity.getRole(),
                entity.isActive()
        );
    }
}
