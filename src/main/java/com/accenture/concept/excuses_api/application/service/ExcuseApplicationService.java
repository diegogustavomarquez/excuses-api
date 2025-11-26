package com.accenture.concept.excuses_api.application.service;

import com.accenture.concept.excuses_api.application.dto.ExcuseDTO;
import com.accenture.concept.excuses_api.domain.model.Excuse;
import com.accenture.concept.excuses_api.domain.service.ExcuseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Servicio de aplicación que coordina entre los adaptadores y el servicio de dominio.
 * Realiza conversiones entre DTOs y entidades de dominio.
 */
@Service
@RequiredArgsConstructor
public class ExcuseApplicationService {
    
    private final ExcuseService excuseService;
    
    public ExcuseDTO createExcuse(ExcuseDTO excuseDTO) {
        Excuse excuse = excuseService.createExcuse(excuseDTO.getText(), excuseDTO.getCategory());
        return mapToDTO(excuse);
    }
    
    public Optional<ExcuseDTO> getExcuseById(Long id) {
        return excuseService.getExcuseById(id).map(this::mapToDTO);
    }
    
    public List<ExcuseDTO> getAllExcuses() {
        return excuseService.getAllExcuses().stream()
                .map(this::mapToDTO)
                .toList();
    }
    
    public void deleteExcuse(Long id) {
        excuseService.deleteExcuse(id);
    }
    
    public List<ExcuseDTO> getExcusesByCategory(String category) {
        return excuseService.getExcusesByCategory(category).stream()
                .map(this::mapToDTO)
                .toList();
    }
    
    private ExcuseDTO mapToDTO(Excuse excuse) {
        return new ExcuseDTO(
                excuse.getId(),
                excuse.getText(),
                excuse.getCategory(),
                excuse.isActive()
        );
    }
}
