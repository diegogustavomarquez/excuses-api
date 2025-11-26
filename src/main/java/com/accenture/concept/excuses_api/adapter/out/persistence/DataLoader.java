package com.accenture.concept.excuses_api.adapter.out.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.accenture.concept.excuses_api.adapter.out.persistence.entity.ExcuseFragmentEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.entity.LawEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.entity.MemeEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.entity.RoleEntity;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.ExcuseFragmentJpaRepository;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.LawJpaRepository;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.MemeJpaRepository;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.RoleJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

/**
 * Cargador de datos iniciales desde JSON
 * Se ejecuta al iniciar la aplicación
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    
    private final ExcuseFragmentJpaRepository fragmentRepository;
    private final LawJpaRepository lawRepository;
    private final MemeJpaRepository memeRepository;
    private final RoleJpaRepository roleRepository;
    private final ResourceLoader resourceLoader;
    private final ObjectMapper objectMapper;
    
    @Override
    public void run(String... args) throws Exception {
        log.info("Iniciando carga de datos iniciales...");
        
        Resource resource = resourceLoader.getResource("classpath:data/init-data.json");
        if (!resource.exists()) {
            log.warn("Archivo de datos iniciales no encontrado: {}", resource.getFilename());
            return;
        }
        
        try (InputStream inputStream = resource.getInputStream()) {
            InitData initData = objectMapper.readValue(inputStream, InitData.class);
            loadRoles(initData.getRoles());
            loadFragments(initData.getFragments());
            loadLaws(initData.getLaws());
            loadMemes(initData.getMemes());
            log.info("✅ Datos iniciales cargados exitosamente");
        } catch (Exception e) {
            log.error("❌ Error al cargar datos iniciales", e);
            throw e;
        }
    }
    
    private void loadRoles(List<Map<String, Object>> roles) {
        if (roles == null || roles.isEmpty()) {
            return;
        }
        log.info("Cargando {} roles...", roles.size());
        roles.forEach(roleMap -> {
            RoleEntity role = new RoleEntity();
            role.setName((String) roleMap.get("name"));
            role.setDescription((String) roleMap.get("description"));
            roleRepository.save(role);
        });
    }
    
    private void loadFragments(List<Map<String, Object>> fragments) {
        if (fragments == null || fragments.isEmpty()) {
            return;
        }
        log.info("Cargando {} fragmentos de excusas...", fragments.size());
        fragments.forEach(fragmentMap -> {
            ExcuseFragmentEntity fragment = new ExcuseFragmentEntity();
            fragment.setContexto((String) fragmentMap.get("contexto"));
            fragment.setCausa((String) fragmentMap.get("causa"));
            fragment.setConsecuencia((String) fragmentMap.get("consecuencia"));
            fragment.setRecomendacion((String) fragmentMap.get("recomendacion"));
            fragment.setRole((String) fragmentMap.get("role"));
            fragment.setActive(true);
            fragmentRepository.save(fragment);
        });
    }
    
    private void loadLaws(List<Map<String, Object>> laws) {
        if (laws == null || laws.isEmpty()) {
            return;
        }
        log.info("Cargando {} leyes/axiomas...", laws.size());
        laws.forEach(lawMap -> {
            LawEntity law = new LawEntity();
            law.setSource((String) lawMap.get("source"));
            law.setText((String) lawMap.get("text"));
            law.setTags(convertTagsToString(lawMap.get("tags")));
            law.setRole((String) lawMap.get("role"));
            law.setActive(true);
            lawRepository.save(law);
        });
    }
    
    private void loadMemes(List<Map<String, Object>> memes) {
        if (memes == null || memes.isEmpty()) {
            return;
        }
        log.info("Cargando {} memes...", memes.size());
        memes.forEach(memeMap -> {
            MemeEntity meme = new MemeEntity();
            meme.setText((String) memeMap.get("text"));
            meme.setTags(convertTagsToString(memeMap.get("tags")));
            meme.setRole((String) memeMap.get("role"));
            meme.setActive(true);
            memeRepository.save(meme);
        });
    }
    
    @SuppressWarnings("unchecked")
    private String convertTagsToString(Object tagsObj) {
        if (tagsObj instanceof List) {
            return String.join(",", (List<String>) tagsObj);
        }
        return (String) tagsObj;
    }
    
    /**
     * Clase auxiliar para deserializar el JSON
     */
    static class InitData {
        private List<Map<String, Object>> fragments;
        private List<Map<String, Object>> laws;
        private List<Map<String, Object>> memes;
        private List<Map<String, Object>> roles;
        
        public List<Map<String, Object>> getFragments() { return fragments; }
        public void setFragments(List<Map<String, Object>> fragments) { this.fragments = fragments; }
        
        public List<Map<String, Object>> getLaws() { return laws; }
        public void setLaws(List<Map<String, Object>> laws) { this.laws = laws; }
        
        public List<Map<String, Object>> getMemes() { return memes; }
        public void setMemes(List<Map<String, Object>> memes) { this.memes = memes; }
        
        public List<Map<String, Object>> getRoles() { return roles; }
        public void setRoles(List<Map<String, Object>> roles) { this.roles = roles; }
    }
}

