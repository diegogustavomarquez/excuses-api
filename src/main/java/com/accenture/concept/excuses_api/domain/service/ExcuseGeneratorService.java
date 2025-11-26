package com.accenture.concept.excuses_api.domain.service;

import com.accenture.concept.excuses_api.domain.model.*;
import com.accenture.concept.excuses_api.domain.port.*;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Random;

/**
 * Servicio de dominio para generar excusas combinando fragmentos, leyes y memes
 */
@RequiredArgsConstructor
public class ExcuseGeneratorService {
    
    private final ExcuseFragmentRepositoryPort fragmentRepository;
    private final LawRepositoryPort lawRepository;
    private final MemeRepositoryPort memeRepository;
    
    /**
     * Genera una excusa simple (solo fragmentos)
     */
    public GeneratedExcuse generateSimpleExcuse(String role) {
        long seed = System.currentTimeMillis();
        return generateSimpleExcuse(role, seed);
    }
    
    /**
     * Genera una excusa simple con seed para reproducibilidad
     */
    public GeneratedExcuse generateSimpleExcuse(String role, long seed) {
        Random random = new Random(seed);
        
        List<ExcuseFragment> fragments = role != null ? 
            fragmentRepository.findByRole(role) : 
            fragmentRepository.findAll();
        
        if (fragments.isEmpty()) {
            return new GeneratedExcuse();
        }
        
        ExcuseFragment fragment = fragments.get(random.nextInt(fragments.size()));
        
        GeneratedExcuse excuse = new GeneratedExcuse();
        excuse.setContexto(fragment.getContexto());
        excuse.setCausa(fragment.getCausa());
        excuse.setConsecuencia(fragment.getConsecuencia());
        excuse.setRecomendacion(fragment.getRecomendacion());
        excuse.setRole(role);
        excuse.setSeed(seed);
        
        return excuse;
    }
    
    /**
     * Genera una excusa + meme
     */
    public GeneratedExcuse generateExcuseWithMeme(String role) {
        long seed = System.currentTimeMillis();
        return generateExcuseWithMeme(role, seed);
    }
    
    /**
     * Genera una excusa + meme con seed
     */
    public GeneratedExcuse generateExcuseWithMeme(String role, long seed) {
        GeneratedExcuse excuse = generateSimpleExcuse(role, seed);
        Random random = new Random(seed + 1);
        
        List<Meme> memes = role != null ? 
            memeRepository.findByRole(role) : 
            memeRepository.findAll();
        
        if (!memes.isEmpty()) {
            Meme meme = memes.get(random.nextInt(memes.size()));
            excuse.setMeme(meme);
        }
        
        return excuse;
    }
    
    /**
     * Genera una excusa + ley
     */
    public GeneratedExcuse generateExcuseWithLaw(String role) {
        long seed = System.currentTimeMillis();
        return generateExcuseWithLaw(role, seed);
    }
    
    /**
     * Genera una excusa + ley con seed
     */
    public GeneratedExcuse generateExcuseWithLaw(String role, long seed) {
        GeneratedExcuse excuse = generateSimpleExcuse(role, seed);
        Random random = new Random(seed + 2);
        
        List<Law> laws = role != null ? 
            lawRepository.findByRole(role) : 
            lawRepository.findAll();
        
        if (!laws.isEmpty()) {
            Law law = laws.get(random.nextInt(laws.size()));
            excuse.setLaw(law);
        }
        
        return excuse;
    }
    
    /**
     * Genera una excusa ULTRA (fragmento + meme + ley)
     */
    public GeneratedExcuse generateUltraExcuse(String role) {
        long seed = System.currentTimeMillis();
        return generateUltraExcuse(role, seed);
    }
    
    /**
     * Genera una excusa ULTRA con seed
     */
    public GeneratedExcuse generateUltraExcuse(String role, long seed) {
        GeneratedExcuse excuse = generateExcuseWithMeme(role, seed);
        Random random = new Random(seed + 2);
        
        List<Law> laws = role != null ? 
            lawRepository.findByRole(role) : 
            lawRepository.findAll();
        
        if (!laws.isEmpty()) {
            Law law = laws.get(random.nextInt(laws.size()));
            excuse.setLaw(law);
        }
        
        return excuse;
    }
    
    /**
     * Obtiene la excusa del día (usando fecha como seed)
     */
    public GeneratedExcuse getDailyExcuse(String role) {
        long seed = System.currentTimeMillis() / (24 * 60 * 60 * 1000);
        return generateUltraExcuse(role, seed);
    }
    
    /**
     * Obtiene ley del día
     */
    public Law getDailyLaw(String role) {
        long seed = System.currentTimeMillis() / (24 * 60 * 60 * 1000);
        Random random = new Random(seed);
        
        List<Law> laws = role != null ? 
            lawRepository.findByRole(role) : 
            lawRepository.findAll();
        
        return laws.isEmpty() ? null : laws.get(random.nextInt(laws.size()));
    }
    
    /**
     * Obtiene meme del día
     */
    public Meme getDailyMeme(String role) {
        long seed = System.currentTimeMillis() / (24 * 60 * 60 * 1000);
        Random random = new Random(seed);
        
        List<Meme> memes = role != null ? 
            memeRepository.findByRole(role) : 
            memeRepository.findAll();
        
        return memes.isEmpty() ? null : memes.get(random.nextInt(memes.size()));
    }
}
