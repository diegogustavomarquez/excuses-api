package com.accenture.concept.excuses_api.domain.port;

import com.accenture.concept.excuses_api.domain.model.Law;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de leyes/axiomas
 */
public interface LawRepositoryPort {
    
    Law save(Law law);
    
    Optional<Law> findById(Long id);
    
    List<Law> findAll();
    
    void delete(Long id);
    
    List<Law> findByRole(String role);
}
