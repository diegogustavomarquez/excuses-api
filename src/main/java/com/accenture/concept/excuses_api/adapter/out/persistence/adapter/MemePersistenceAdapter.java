package com.accenture.concept.excuses_api.adapter.out.persistence.adapter;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.MemeEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.MemeJpaRepository;
import com.accenture.concept.excuses_api.domain.model.Meme;
import com.accenture.concept.excuses_api.domain.port.MemeRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia para memes
 */
@Component
@RequiredArgsConstructor
public class MemePersistenceAdapter implements MemeRepositoryPort {
    
    private final MemeJpaRepository repository;
    
    @Override
    public Meme save(Meme meme) {
        MemeEntity entity = mapToEntity(meme);
        MemeEntity saved = repository.save(entity);
        return mapToDomain(saved);
    }
    
    @Override
    public Optional<Meme> findById(Long id) {
        return repository.findById(id).map(this::mapToDomain);
    }
    
    @Override
    public List<Meme> findAll() {
        return repository.findAll().stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
    
    @Override
    public List<Meme> findByRole(String role) {
        return repository.findByRole(role).stream()
                .map(this::mapToDomain)
                .toList();
    }
    
    private MemeEntity mapToEntity(Meme meme) {
        MemeEntity entity = new MemeEntity();
        entity.setId(meme.getId());
        entity.setText(meme.getText());
        entity.setTags(meme.getTags());
        entity.setRole(meme.getRole());
        entity.setActive(meme.isActive());
        return entity;
    }
    
    private Meme mapToDomain(MemeEntity entity) {
        return new Meme(
                entity.getId(),
                entity.getText(),
                entity.getTags(),
                entity.getRole(),
                entity.isActive()
        );
    }
}
