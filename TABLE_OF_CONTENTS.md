# 📖 Table of Contents - Excuses API Documentation

## 🗺️ Mapa de Documentación

Este proyecto incluye documentación completa. Elige por dónde empezar:

---

## 🚀 Empezar Rápido (2 minutos)

→ **[QUICK_REFERENCE.md](./QUICK_REFERENCE.md)**
- Comandos esenciales
- Endpoints cheatsheet
- Troubleshooting rápido
- URLs útiles

---

## 📘 Guías Completas

### 1. **README.md** (20 minutos)
   **¿Qué es este proyecto?**
   - Overview completo
   - Features principales
   - Estructura del proyecto
   - Tecnologías usadas
   - Ejemplos de respuesta JSON
   - Niveles de completitud (Mojarrita → White Shark → Megalodon)

   → **[Leer README.md](./README.md)**

### 2. **DEPLOYMENT.md** (15 minutos)
   **¿Cómo ejecutar la aplicación?**
   - Requisitos previos
   - Pasos de compilación
   - Cómo ejecutar la app
   - Testing con cURL/Swagger
   - Troubleshooting detallado
   - Variables de entorno

   → **[Leer DEPLOYMENT.md](./DEPLOYMENT.md)**

### 3. **HEXAGONAL_ARCHITECTURE.md** (25 minutos)
   **¿Cómo está diseñado internamente?**
   - Explicación de arquitectura hexagonal
   - Diagram de capas
   - Responsabilidades de cada capa
   - Flow de una solicitud HTTP
   - Ventajas del patrón
   - Cómo agregar nuevas funcionalidades

   → **[Leer HEXAGONAL_ARCHITECTURE.md](./HEXAGONAL_ARCHITECTURE.md)**

### 4. **SUMMARY.md** (20 minutos)
   **¿Qué se implementó exactamente?**
   - Métricas de implementación
   - Listado de clases y archivos
   - Endpoints documentados
   - Datos precargados
   - Tests incluidos
   - Stack tecnológico

   → **[Leer SUMMARY.md](./SUMMARY.md)**

---

## 📚 Documentación Especial

### Challenge Specification
→ **[docs/README_Excusas_Sharks.md](./docs/README_Excusas_Sharks.md)**
- Enunciado original del Java Sharks Challenge
- Requisitos del proyecto
- Criterios de evaluación

### Diagramas UML
→ **[docs/uml/](./docs/uml/)**
- `architecture.puml` - Componentes del sistema
- `sequence_diagram.puml` - Flow ULTRA excuse
- `components_diagram.puml` - Relaciones entre componentes

---

## 🧭 Navegación por Rol

### Para Desarrolladores
1. Empezar con: **QUICK_REFERENCE.md**
2. Compilar con: **DEPLOYMENT.md** (sección Build)
3. Entender código con: **HEXAGONAL_ARCHITECTURE.md**
4. Ver detalles con: **src/main/java/** (código comentado)

### Para DevOps/SRE
1. Empezar con: **QUICK_REFERENCE.md**
2. Deployment con: **DEPLOYMENT.md**
3. Monitoreo: Ver logs en consola
4. BD: Acceder a H2 Console

### Para Product Managers
1. Ver capacidades: **README.md**
2. API endpoints: **QUICK_REFERENCE.md** (sección Endpoints)
3. Ejemplos: **README.md** (JSON responses)

### Para Arquitectos
1. Design patterns: **HEXAGONAL_ARCHITECTURE.md**
2. Tech stack: **SUMMARY.md** (Stack Tecnológico)
3. Diagramas: **docs/uml/**
4. Código fuente: **src/** (structure)

---

## 📋 Checklist por Sección

### Si necesitas... → Lee esto

| Necesidad | Documento |
|-----------|-----------|
| **Cómo empezar rápido** | QUICK_REFERENCE.md |
| **Compilar el proyecto** | DEPLOYMENT.md |
| **Ejecutar la app** | DEPLOYMENT.md |
| **Probar endpoints** | QUICK_REFERENCE.md + DEPLOYMENT.md |
| **Entender arquitectura** | HEXAGONAL_ARCHITECTURE.md |
| **Ver qué se implementó** | SUMMARY.md |
| **Conocer el tech stack** | README.md + SUMMARY.md |
| **Diagrama de clases** | docs/uml/architecture.puml |
| **Ver ejemplo JSON** | README.md (Response Example) |
| **Database config** | DEPLOYMENT.md (H2 Console) |
| **Troubleshooting** | DEPLOYMENT.md (Troubleshooting) |
| **Especificación original** | docs/README_Excusas_Sharks.md |

---

## 🔍 Búsqueda Rápida

### Endpoints
**Documento**: QUICK_REFERENCE.md / README.md  
Busca: `GET /api/v1/excuses/`

### Database
**Documento**: DEPLOYMENT.md  
Busca: `H2 Console` o `jdbc:h2:`

### Architecture
**Documento**: HEXAGONAL_ARCHITECTURE.md  
Busca: `Diagrama de Capas` o `Flujo de solicitud`

### Tests
**Documento**: SUMMARY.md  
Busca: `ExcuseGeneratorServiceTest`

### Troubleshooting
**Documento**: DEPLOYMENT.md  
Busca: `Troubleshooting` o `❌ ERROR`

---

## 📊 Resumen de Documentos

| Doc | Tipo | Tiempo | Para Quién |
|-----|------|--------|-----------|
| **README.md** | Overview | 20 min | Todos |
| **QUICK_REFERENCE.md** | Cheatsheet | 2 min | Developers |
| **DEPLOYMENT.md** | How-to | 15 min | DevOps/Devs |
| **HEXAGONAL_ARCHITECTURE.md** | Technical | 25 min | Architects/Devs |
| **SUMMARY.md** | Metrics | 20 min | Tech Leads |
| **HELP.md** | Legacy | - | Legacy |
| **docs/README_Excusas_Sharks.md** | Spec | - | Reference |

---

## 🎯 Rutas Recomendadas

### Ruta "Estoy en Apuro" (5 min)
1. QUICK_REFERENCE.md
2. Copia comando: `java -jar target/excuses-api-0.0.1-SNAPSHOT.jar`
3. Abre: http://localhost:8080/swagger-ui.html
4. ¡Listo! 🚀

### Ruta "Necesito Entender Todo" (60 min)
1. README.md (20 min) - overview
2. DEPLOYMENT.md (15 min) - cómo ejecutar
3. HEXAGONAL_ARCHITECTURE.md (25 min) - cómo funciona

### Ruta "Voy a Mantener Esto" (90 min)
1. README.md (20 min)
2. HEXAGONAL_ARCHITECTURE.md (25 min)
3. SUMMARY.md (20 min)
4. Revisar código en `src/` (25 min)

### Ruta "Me lo Pidieron Ayer" (10 min)
1. QUICK_REFERENCE.md (2 min)
2. DEPLOYMENT.md Build section (3 min)
3. DEPLOYMENT.md Run section (3 min)
4. Probar en Swagger (2 min)

---

## 📞 Preguntas Frecuentes

### P: ¿Por dónde empiezo?
**R**: Lee QUICK_REFERENCE.md (2 min), luego README.md (20 min)

### P: ¿Cómo ejecuto la app?
**R**: Ver DEPLOYMENT.md (sección "Ejecutar la Aplicación")

### P: ¿Cómo probo los endpoints?
**R**: QUICK_REFERENCE.md (sección "Endpoints") o usa Swagger UI

### P: ¿Cómo se estructura el código?
**R**: HEXAGONAL_ARCHITECTURE.md (sección "Diagrama de Capas")

### P: ¿Qué se implementó?
**R**: SUMMARY.md (sección "Métricas de Implementación")

### P: Algo no funciona ¿qué hago?
**R**: DEPLOYMENT.md (sección "Troubleshooting")

### P: ¿Necesito instalar algo?
**R**: DEPLOYMENT.md (sección "Requisitos Previos")

### P: ¿Hay tests?
**R**: Sí, SUMMARY.md (sección "Tests Implementados")

---

## 🔗 Enlaces Rápidos

### Dentro del Proyecto
- [README.md](./README.md) - Main documentation
- [QUICK_REFERENCE.md](./QUICK_REFERENCE.md) - Cheatsheet
- [DEPLOYMENT.md](./DEPLOYMENT.md) - How to run
- [HEXAGONAL_ARCHITECTURE.md](./HEXAGONAL_ARCHITECTURE.md) - Architecture
- [SUMMARY.md](./SUMMARY.md) - Technical details
- [docs/README_Excusas_Sharks.md](./docs/README_Excusas_Sharks.md) - Challenge spec
- [src/](./src/) - Source code

### Recursos Externos
- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)
- [PlantUML](https://plantuml.com/)

---

## 📈 Niveles de Lectura

### Nivel 1: Superficie (5 minutos)
- QUICK_REFERENCE.md

### Nivel 2: Práctico (15 minutos)
- QUICK_REFERENCE.md + DEPLOYMENT.md

### Nivel 3: Completo (1 hora)
- README.md + DEPLOYMENT.md + HEXAGONAL_ARCHITECTURE.md

### Nivel 4: Profundo (2 horas)
- Todos los .md + code review

---

## ✅ Validación

Para verificar que todo está funcionando:
1. Lee: QUICK_REFERENCE.md
2. Ejecuta: `java -jar target/excuses-api-0.0.1-SNAPSHOT.jar`
3. Abre: http://localhost:8080/swagger-ui.html
4. Prueba: GET /api/v1/excuses/health
5. ✅ Success

---

## 🎓 Learning Path

Si quieres aprender de este proyecto:

1. **Hexagonal Architecture** → HEXAGONAL_ARCHITECTURE.md
2. **Spring Boot** → DEPLOYMENT.md + código en src/
3. **REST APIs** → QUICK_REFERENCE.md + Swagger UI
4. **Unit Testing** → SUMMARY.md (Tests section) + tests/
5. **Database Design** → SUMMARY.md (Data section)

---

## 💡 Documento "One-Pager"

Si solo tienes 1 página para explicar el proyecto → **README.md**

Si solo tienes 1 minuto → **QUICK_REFERENCE.md**

Si solo tienes 5 minutos → **README.md** (primeras 2 secciones)

---

## 🦈 Última Sugerencia

**Comienza aquí**: QUICK_REFERENCE.md → ¡A ejecutar! 🚀

Cuando tengas dudas → Consulta la tabla arriba (Checklist por Sección)

---

*Tabla de contenidos generada: 2025-11-25*  
*Estado: ✅ Completo y navegable*  
*Documentos: 7 (4 principales + 3 especiales)*
