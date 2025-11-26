package com.accenture.concept.excuses_api.adapter.out.persistence.adapter;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.ExcuseEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.ExcuseJpaRepository;
import com.accenture.concept.excuses_api.domain.model.Excuse;
import com.accenture.concept.excuses_api.domain.port.ExcuseRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de salida (Output Adapter) que implementa el puerto de persistencia.
 * Adapta las operaciones del dominio a las operaciones JPA.
 */
@Component
@RequiredArgsConstructor
public class ExcusePersistenceAdapter implements ExcuseRepositoryPort {
    
    private final ExcuseJpaRepository excuseJpaRepository;
    
    @Override
    public Excuse save(Excuse excuse) {
        ExcuseEntity entity = mapToEntity(excuse);
        ExcuseEntity saved = excuseJpaRepository.save(entity);
        return mapToDomain(saved);
    }
    
    @Override
    public Optional<Excuse> findById(Long id) {
        return excuseJpaRepository.findById(id).map(this::mapToDomain);
    }
    
    @Override
    public List<Excuse> findAll() {
        return excuseJpaRepository.findAll().stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    @Override
    public void delete(Long id) {
        excuseJpaRepository.deleteById(id);
    }
    
    @Override
    public List<Excuse> findByCategory(String category) {
        return excuseJpaRepository.findByCategory(category).stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    private ExcuseEntity mapToEntity(Excuse excuse) {
        ExcuseEntity entity = new ExcuseEntity();
        entity.setId(excuse.getId());
        entity.setText(excuse.getText());
        entity.setCategory(excuse.getCategory());
        entity.setActive(excuse.isActive());
        return entity;
    }
    
    private Excuse mapToDomain(ExcuseEntity entity) {
        return new Excuse(
                entity.getId(),
                entity.getText(),
                entity.getCategory(),
                entity.isActive()
        );
    }
}
