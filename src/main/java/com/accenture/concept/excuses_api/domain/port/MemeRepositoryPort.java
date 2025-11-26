package com.accenture.concept.excuses_api.domain.port;

import com.accenture.concept.excuses_api.domain.model.Meme;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de memes
 */
public interface MemeRepositoryPort {
    
    Meme save(Meme meme);
    
    Optional<Meme> findById(Long id);
    
    List<Meme> findAll();
    
    void delete(Long id);
    
    List<Meme> findByRole(String role);
}
