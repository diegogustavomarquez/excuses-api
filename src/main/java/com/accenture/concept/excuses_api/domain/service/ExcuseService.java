package com.accenture.concept.excuses_api.domain.service;

import com.accenture.concept.excuses_api.domain.model.Excuse;
import com.accenture.concept.excuses_api.domain.port.ExcuseRepositoryPort;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Optional;

/**
 * Servicio de dominio que contiene la lógica de negocio para las excusas.
 * Utiliza el puerto de repositorio para persistencia.
 */
@RequiredArgsConstructor
public class ExcuseService {
    
    private final ExcuseRepositoryPort excuseRepositoryPort;
    
    public Excuse createExcuse(String text, String category) {
        Excuse excuse = new Excuse();
        excuse.setText(text);
        excuse.setCategory(category);
        excuse.setActive(true);
        return excuseRepositoryPort.save(excuse);
    }
    
    public Optional<Excuse> getExcuseById(Long id) {
        return excuseRepositoryPort.findById(id);
    }
    
    public List<Excuse> getAllExcuses() {
        return excuseRepositoryPort.findAll();
    }
    
    public void deleteExcuse(Long id) {
        excuseRepositoryPort.delete(id);
    }
    
    public List<Excuse> getExcusesByCategory(String category) {
        return excuseRepositoryPort.findByCategory(category);
    }
}
