package com.accenture.concept.excuses_api.domain.port;

import com.accenture.concept.excuses_api.domain.model.Excuse;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida (Output Port) para la persistencia de excusas.
 * Define el contrato que debe cumplir cualquier implementación de repositorio.
 */
public interface ExcuseRepositoryPort {
    
    Excuse save(Excuse excuse);
    
    Optional<Excuse> findById(Long id);
    
    List<Excuse> findAll();
    
    void delete(Long id);
    
    List<Excuse> findByCategory(String category);
}
