package com.accenture.concept.excuses_api.domain.port;

import com.accenture.concept.excuses_api.domain.model.ExcuseFragment;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de fragmentos de excusas
 */
public interface ExcuseFragmentRepositoryPort {
    
    ExcuseFragment save(ExcuseFragment fragment);
    
    Optional<ExcuseFragment> findById(Long id);
    
    List<ExcuseFragment> findAll();
    
    void delete(Long id);
    
    List<ExcuseFragment> findByRole(String role);
}
