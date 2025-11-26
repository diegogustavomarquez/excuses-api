package com.accenture.concept.excuses_api.application.service;

import com.accenture.concept.excuses_api.application.dto.*;
import com.accenture.concept.excuses_api.domain.model.*;
import com.accenture.concept.excuses_api.domain.service.ExcuseGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Servicio de aplicación para generación de excusas
 * Coordina entre adaptadores y servicios de dominio
 */
@Service
@RequiredArgsConstructor
public class ExcuseGeneratorApplicationService {
    
    private final ExcuseGeneratorService generatorService;
    
    /**
     * Genera una excusa simple
     */
    public GeneratedExcuseDTO generateSimpleExcuse(String role) {
        GeneratedExcuse excuse = generatorService.generateSimpleExcuse(role);
        return mapToDTO(excuse);
    }
    
    /**
     * Genera una excusa simple con seed específico
     */
    public GeneratedExcuseDTO generateSimpleExcuse(String role, long seed) {
        GeneratedExcuse excuse = generatorService.generateSimpleExcuse(role, seed);
        return mapToDTO(excuse);
    }
    
    /**
     * Genera una excusa + meme
     */
    public GeneratedExcuseDTO generateExcuseWithMeme(String role) {
        GeneratedExcuse excuse = generatorService.generateExcuseWithMeme(role);
        return mapToDTO(excuse);
    }
    
    /**
     * Genera una excusa + meme con seed
     */
    public GeneratedExcuseDTO generateExcuseWithMeme(String role, long seed) {
        GeneratedExcuse excuse = generatorService.generateExcuseWithMeme(role, seed);
        return mapToDTO(excuse);
    }
    
    /**
     * Genera una excusa + ley
     */
    public GeneratedExcuseDTO generateExcuseWithLaw(String role) {
        GeneratedExcuse excuse = generatorService.generateExcuseWithLaw(role);
        return mapToDTO(excuse);
    }
    
    /**
     * Genera una excusa + ley con seed
     */
    public GeneratedExcuseDTO generateExcuseWithLaw(String role, long seed) {
        GeneratedExcuse excuse = generatorService.generateExcuseWithLaw(role, seed);
        return mapToDTO(excuse);
    }
    
    /**
     * Genera una excusa ULTRA (fragmento + meme + ley)
     */
    public GeneratedExcuseDTO generateUltraExcuse(String role) {
        GeneratedExcuse excuse = generatorService.generateUltraExcuse(role);
        return mapToDTO(excuse);
    }
    
    /**
     * Genera una excusa ULTRA con seed
     */
    public GeneratedExcuseDTO generateUltraExcuse(String role, long seed) {
        GeneratedExcuse excuse = generatorService.generateUltraExcuse(role, seed);
        return mapToDTO(excuse);
    }
    
    /**
     * Obtiene la excusa del día
     */
    public GeneratedExcuseDTO getDailyExcuse(String role) {
        GeneratedExcuse excuse = generatorService.getDailyExcuse(role);
        return mapToDTO(excuse);
    }
    
    /**
     * Obtiene la ley del día
     */
    public LawDTO getDailyLaw(String role) {
        Law law = generatorService.getDailyLaw(role);
        return law != null ? mapLawToDTO(law) : null;
    }
    
    /**
     * Obtiene el meme del día
     */
    public MemeDTO getDailyMeme(String role) {
        Meme meme = generatorService.getDailyMeme(role);
        return meme != null ? mapMemeToDTO(meme) : null;
    }
    
    private GeneratedExcuseDTO mapToDTO(GeneratedExcuse excuse) {
        GeneratedExcuseDTO dto = new GeneratedExcuseDTO();
        dto.setContexto(excuse.getContexto());
        dto.setCausa(excuse.getCausa());
        dto.setConsecuencia(excuse.getConsecuencia());
        dto.setRecomendacion(excuse.getRecomendacion());
        dto.setRole(excuse.getRole());
        dto.setSeed(excuse.getSeed());
        
        if (excuse.getMeme() != null) {
            dto.setMeme(mapMemeToDTO(excuse.getMeme()));
        }
        if (excuse.getLaw() != null) {
            dto.setLaw(mapLawToDTO(excuse.getLaw()));
        }
        
        return dto;
    }
    
    private MemeDTO mapMemeToDTO(Meme meme) {
        return new MemeDTO(
                meme.getId(),
                meme.getText(),
                meme.getTags(),
                meme.getRole(),
                meme.isActive()
        );
    }
    
    private LawDTO mapLawToDTO(Law law) {
        return new LawDTO(
                law.getId(),
                law.getSource(),
                law.getText(),
                law.getTags(),
                law.getRole(),
                law.isActive()
        );
    }
}
