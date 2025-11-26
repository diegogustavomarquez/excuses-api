package com.accenture.concept.excuses_api.adapter.in.web;

import com.accenture.concept.excuses_api.application.dto.*;
import com.accenture.concept.excuses_api.application.service.ExcuseGeneratorApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * API REST para generación de excusas tech
 * Modo SHARK: Combina fragmentos, memes y leyes
 */
@RestController
@RequestMapping("/api/v1/excuses")
@RequiredArgsConstructor
@Tag(name = "Excuses Generator", description = "API para generar excusas tech combinando fragmentos, memes y leyes")
public class ExcuseController {
    
    private final ExcuseGeneratorApplicationService generatorService;
    
    @GetMapping("/random")
    @Operation(summary = "Genera una excusa aleatoria simple")
    public ResponseEntity<GeneratedExcuseDTO> getRandomExcuse(
            @Parameter(description = "Rol del usuario (dev, qa, devops, pm, sre)")
            @RequestParam(required = false) String role) {
        GeneratedExcuseDTO excuse = generatorService.generateSimpleExcuse(role);
        return ResponseEntity.ok(excuse);
    }
    
    @GetMapping("/random/with-meme")
    @Operation(summary = "Genera una excusa aleatoria + meme")
    public ResponseEntity<GeneratedExcuseDTO> getRandomExcuseWithMeme(
            @Parameter(description = "Rol del usuario")
            @RequestParam(required = false) String role) {
        GeneratedExcuseDTO excuse = generatorService.generateExcuseWithMeme(role);
        return ResponseEntity.ok(excuse);
    }
    
    @GetMapping("/random/with-law")
    @Operation(summary = "Genera una excusa aleatoria + ley/axioma")
    public ResponseEntity<GeneratedExcuseDTO> getRandomExcuseWithLaw(
            @Parameter(description = "Rol del usuario")
            @RequestParam(required = false) String role) {
        GeneratedExcuseDTO excuse = generatorService.generateExcuseWithLaw(role);
        return ResponseEntity.ok(excuse);
    }
    
    @GetMapping("/ultra")
    @Operation(summary = "MODO ULTRA SHARK - Excusa + Meme + Ley")
    public ResponseEntity<GeneratedExcuseDTO> getUltraExcuse(
            @Parameter(description = "Rol del usuario")
            @RequestParam(required = false) String role) {
        GeneratedExcuseDTO excuse = generatorService.generateUltraExcuse(role);
        return ResponseEntity.ok(excuse);
    }
    
    @GetMapping("/daily")
    @Operation(summary = "Excusa del día (reproducible)")
    public ResponseEntity<GeneratedExcuseDTO> getDailyExcuse(
            @Parameter(description = "Rol del usuario")
            @RequestParam(required = false) String role) {
        GeneratedExcuseDTO excuse = generatorService.getDailyExcuse(role);
        return ResponseEntity.ok(excuse);
    }
    
    @GetMapping("/daily/law")
    @Operation(summary = "Ley del día (reproducible)")
    public ResponseEntity<LawDTO> getDailyLaw(
            @Parameter(description = "Rol del usuario")
            @RequestParam(required = false) String role) {
        LawDTO law = generatorService.getDailyLaw(role);
        return law != null ? ResponseEntity.ok(law) : ResponseEntity.noContent().build();
    }
    
    @GetMapping("/daily/meme")
    @Operation(summary = "Meme del día (reproducible)")
    public ResponseEntity<MemeDTO> getDailyMeme(
            @Parameter(description = "Rol del usuario")
            @RequestParam(required = false) String role) {
        MemeDTO meme = generatorService.getDailyMeme(role);
        return meme != null ? ResponseEntity.ok(meme) : ResponseEntity.noContent().build();
    }
    
    @GetMapping("/random/seed/{seed}")
    @Operation(summary = "Genera excusa con seed específico para reproducibilidad")
    public ResponseEntity<GeneratedExcuseDTO> getExcuseWithSeed(
            @Parameter(description = "Seed para generación reproducible")
            @PathVariable long seed,
            @Parameter(description = "Rol del usuario")
            @RequestParam(required = false) String role) {
        GeneratedExcuseDTO excuse = generatorService.generateSimpleExcuse(role, seed);
        return ResponseEntity.ok(excuse);
    }
    
    @GetMapping("/role/{role}")
    @Operation(summary = "Obtener múltiples excusas para un rol específico")
    public ResponseEntity<List<GeneratedExcuseDTO>> getExcusesForRole(
            @Parameter(description = "Rol del usuario (dev, qa, devops, pm, sre)")
            @PathVariable String role,
            @Parameter(description = "Cantidad de excusas a generar (1-5)")
            @RequestParam(defaultValue = "3") int count) {
        List<GeneratedExcuseDTO> excuses = new java.util.ArrayList<>();
        for (int i = 0; i < Math.min(count, 5); i++) {
            excuses.add(generatorService.generateUltraExcuse(role));
        }
        return ResponseEntity.ok(excuses);
    }
}

