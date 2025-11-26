package com.accenture.concept.excuses_api.domain.port;

import com.accenture.concept.excuses_api.domain.model.Role;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de roles
 */
public interface RoleRepositoryPort {
    
    Role save(Role role);
    
    Optional<Role> findById(Long id);
    
    List<Role> findAll();
    
    void delete(Long id);
    
    Optional<Role> findByName(String name);
}
