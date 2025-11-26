# 🦈 Excuses API - Java Sharks Challenge

## ¡Bienvenido Shark! 🦈💻

Esta es la implementación **completa y funcional** de la **API REST de Excusas Tech**, desarrollada siguiendo la **Arquitectura Hexagonal**, con **Spring Boot 4.0**, **H2 en memoria**, **JPA/Hibernate** y **Swagger/OpenAPI**.

---

## 🎯 Objetivos Cumplidos

✅ **API REST funcional** con múltiples endpoints  
✅ **Arquitectura Hexagonal** (Domain-driven design)  
✅ **Base de datos H2** en memoria con datos precargados  
✅ **Generador reproducible** de excusas con seed  
✅ **Swagger/OpenAPI** documentación automática  
✅ **Tests unitarios** con Mockito  
✅ **Diagramas PlantUML** (arquitectura, secuencia, componentes)  
✅ **Carga de datos automática** desde JSON al startup  
✅ **Código compilable** y totalmente funcional  

---

## 📦 Estructura del Proyecto

```
excuses-api/
├── src/
│   ├── main/
│   │   ├── java/com/accenture/concept/excuses_api/
│   │   │   ├── domain/                          # 🎯 Lógica de negocio
│   │   │   │   ├── model/                       # Entidades de dominio
│   │   │   │   │   ├── Excuse.java
│   │   │   │   │   ├── ExcuseFragment.java
│   │   │   │   │   ├── Law.java
│   │   │   │   │   ├── Meme.java
│   │   │   │   │   ├── Role.java
│   │   │   │   │   └── GeneratedExcuse.java
│   │   │   │   ├── port/                        # Puertos (interfaces)
│   │   │   │   │   ├── ExcuseRepositoryPort.java
│   │   │   │   │   ├── ExcuseFragmentRepositoryPort.java
│   │   │   │   │   ├── LawRepositoryPort.java
│   │   │   │   │   ├── MemeRepositoryPort.java
│   │   │   │   │   └── RoleRepositoryPort.java
│   │   │   │   └── service/                     # Servicios de dominio
│   │   │   │       ├── ExcuseService.java
│   │   │   │       └── ExcuseGeneratorService.java
│   │   │   ├── application/                     # Capa de aplicación
│   │   │   │   ├── dto/                         # Objetos de transferencia
│   │   │   │   │   ├── ExcuseDTO.java
│   │   │   │   │   ├── ExcuseFragmentDTO.java
│   │   │   │   │   ├── LawDTO.java
│   │   │   │   │   ├── MemeDTO.java
│   │   │   │   │   ├── RoleDTO.java
│   │   │   │   │   └── GeneratedExcuseDTO.java
│   │   │   │   └── service/                     # Servicios de aplicación
│   │   │   │       ├── ExcuseApplicationService.java
│   │   │   │       └── ExcuseGeneratorApplicationService.java
│   │   │   ├── adapter/                         # Adaptadores
│   │   │   │   ├── in/                          # Adaptadores de entrada
│   │   │   │   │   └── web/
│   │   │   │   │       ├── ExcuseController.java
│   │   │   │   │       └── HealthResponse.java
│   │   │   │   └── out/                         # Adaptadores de salida
│   │   │   │       └── persistence/
│   │   │   │           ├── Entity/               # Entidades JPA
│   │   │   │           ├── Repository/          # Repositorios Spring Data
│   │   │   │           ├── Adapter/             # Implementadores de puertos
│   │   │   │           └── DataLoader.java      # Cargador de datos
│   │   │   └── config/
│   │   │       └── HexagonalConfig.java         # Configuración Spring
│   │   └── resources/
│   │       ├── application.properties           # Configuración
│   │       └── data/
│   │           └── init-data.json               # Datos iniciales
│   └── test/
│       └── java/
│           ├── ExcusesApiApplicationTests.java
│           └── domain/service/
│               └── ExcuseGeneratorServiceTest.java
├── docs/
│   ├── uml/
│   │   ├── architecture.puml
│   │   ├── sequence_diagram.puml
│   │   └── components_diagram.puml
│   ├── json/                                    # JSONs de ejemplo
│   │   ├── init-data.json
│   │   ├── ...
│   ├── ACTUATOR_HEALTH.md
│   ├── DEPLOYMENT.md
│   ├── HELP.md
│   ├── HEXAGONAL_ARCHITECTURE.md
│   ├── INDEX.md
│   ├── MANIFEST.md
│   ├── PERSISTENCE_REFACTORING.md
│   ├── PERSISTENCE_STRUCTURE.md
│   ├── QUICK_REFERENCE.md
│   ├── README_Excusas_Sharks.md                 # Enunciado
│   ├── REFACTORING_SUMMARY.md
│   ├── START.md
│   ├── SUMMARY.md
│   └── TABLE_OF_CONTENTS.md
├── pom.xml
└── README.md                                     # Este archivo
```

---

## 🚀 Quick Start

### 1️⃣ Compilar el proyecto
```bash
cd excuses-api
mvn clean compile
```

### 2️⃣ Ejecutar tests
```bash
mvn test
```

### 3️⃣ Empaquetar JAR
```bash
mvn clean package
```

### 4️⃣ Ejecutar la aplicación
```bash
mvn spring-boot:run
# O si prefieres el JAR
java -jar target/excuses-api-0.0.1-SNAPSHOT.jar
```

---

## 📡 Endpoints de la API

### ✨ Excusas Aleatorias

| Endpoint | Método | Descripción |
|----------|--------|-------------|
| `/api/v1/excuses/random` | GET | Excusa simple aleatoria |
| `/api/v1/excuses/random?role=dev` | GET | Excusa para rol específico |
| `/api/v1/excuses/random/with-meme` | GET | Excusa + Meme |
| `/api/v1/excuses/random/with-law` | GET | Excusa + Ley/Axioma |
| `/api/v1/excuses/ultra` | GET | **MODO ULTRA SHARK**: Excusa + Meme + Ley |
| `/api/v1/excuses/random/seed/{seed}` | GET | Excusa con seed reproducible |

### 📅 Excusas del Día

| Endpoint | Método | Descripción |
|----------|--------|-------------|
| `/api/v1/excuses/daily` | GET | Excusa del día (reproducible) |
| `/api/v1/excuses/daily/law` | GET | Ley del día |
| `/api/v1/excuses/daily/meme` | GET | Meme del día |

### 👤 Por Rol

| Endpoint | Método | Descripción |
|----------|--------|-------------|
| `/api/v1/excuses/role/{role}` | GET | Excusa ULTRA para rol específico |

### 🏥 Health

| Endpoint | Método | Descripción |
|----------|--------|-------------|
| `/api/v1/excuses/health` | GET | Health check |

---

## 🧪 Ejemplo de Respuesta (MODO ULTRA)

```bash
curl http://localhost:8080/api/v1/excuses/ultra?role=dev
```

**Respuesta:**
```json
{
  "contexto": "Estábamos deployando un hotfix",
  "causa": "el token de CI/CD venció",
  "consecuencia": "tuvimos que hacer rollback",
  "recomendacion": "automatizar la rotación de secretos",
  "meme": {
    "id": 3,
    "text": "El backlog crece más rápido que la inflación.",
    "tags": "argentina,pm,dev,backlog",
    "role": "pm",
    "active": true
  },
  "law": {
    "id": 4,
    "source": "Hofstadter",
    "text": "Hofstadter dice que todo proyecto lleva el doble del tiempo, incluso si tenés en cuenta la Ley de Hofstadter.",
    "tags": "tiempo,estimaciones,sprints,proyectos",
    "role": "dev",
    "active": true
  },
  "role": "dev",
  "seed": 1234567890
}
```

---

## 📚 Documentación Swagger

Una vez que la aplicación esté corriendo, accede a:

```
http://localhost:8080/swagger-ui.html
```

O directamente a la documentación OpenAPI:

```
http://localhost:8080/v3/api-docs
```

---

## 💾 Base de Datos H2

### Configuración
- **URL**: `jdbc:h2:mem:excusesdb`
- **Usuario**: `sa`
- **Contraseña**: (vacía)
- **DDL Auto**: `create-drop` (se recrea en cada inicio)

### Datos Precargados Automáticamente
Al iniciar la aplicación, se cargan automáticamente desde `src/main/resources/data/init-data.json`:

- ✅ 5 Roles (dev, qa, devops, pm, sre)
- ✅ 8 Fragmentos de excusas
- ✅ 10 Leyes/axiomas
- ✅ 15 Memes

Puedes ver los logs en la salida:
```
INFO 18904 --- [excuses-api] [...DataLoader] : Cargando 5 roles...
INFO 18904 --- [excuses-api] [...DataLoader] : Cargando 8 fragmentos de excusas...
INFO 18904 --- [excuses-api] [...DataLoader] : Cargando 10 leyes/axiomas...
INFO 18904 --- [excuses-api] [...DataLoader] : Cargando 15 memes...
INFO 18904 --- [excuses-api] [...DataLoader] : ✅ Datos iniciales cargados exitosamente
```

---

## 🧬 Arquitectura Hexagonal

La aplicación está estructura en capas claramente separadas:

```
┌─────────────────────────────────────────┐
│  REST Controller (Input Adapter)        │
│  @RestController /api/v1/excuses        │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│  Application Layer                      │
│  ExcuseGeneratorApplicationService      │
│  (Mapeo de DTOs & Orquestación)         │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│  Domain Layer (Núcleo del Negocio)      │
│  ExcuseGeneratorService                 │
│  (Lógica pura, sin frameworks)          │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│  Ports (Interfaces)                     │
│  ExcuseFragmentRepositoryPort           │
│  LawRepositoryPort                      │
│  MemeRepositoryPort                     │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│  Output Adapters (Persistence)          │
│  ExcuseFragmentPersistenceAdapter       │
│  LawPersistenceAdapter                  │
│  MemePersistenceAdapter                 │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│  Data Access Layer (JPA/Hibernate)      │
│  ExcuseFragmentJpaRepository            │
│  LawJpaRepository                       │
│  MemeJpaRepository                      │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│  H2 In-Memory Database                  │
│  Tables: excuses, laws, memes, roles    │
└─────────────────────────────────────────┘
```

### Ventajas de la Arquitectura Hexagonal

✅ **Independencia del Framework**: Lógica de negocio no depende de Spring  
✅ **Testeable**: Fácil mockear puertos en tests  
✅ **Mantenible**: Cambios en tecnología sin afectar negocio  
✅ **Escalable**: Agregar nuevos adaptadores sin tocar el dominio  
✅ **Clean Code**: Responsabilidades claramente separadas  

---

## 🧪 Tests

### Ejecutar Tests Unitarios
```bash
mvn test
```

### Coverage
```bash
mvn test jacoco:report
```

### Test Suite Incluido

**ExcuseGeneratorServiceTest.java** - Pruebas del generador:
- ✅ Generación reproducible con seed
- ✅ Seeds distintos generan excusas diferentes
- ✅ Incluir memes en las excusas
- ✅ Incluir leyes en las excusas
- ✅ Modo ULTRA (fragmento + meme + ley)
- ✅ Excusa del día reproducible

**ExcusesApiApplicationTests.java** - Test de contexto Spring y carga de datos

---

## 📊 Diagramas UML

Ver documentación en `/docs/uml/`:

- **architecture.puml** - Diagrama de clases y arquitectura
- **sequence_diagram.puml** - Flujo de generación de excusa
- **components_diagram.puml** - Componentes del sistema

Para visualizar, usar [PlantUML Online](https://www.plantuml.com/plantuml/uml/)

---

## 🔧 Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|----------|
| **Java** | 21 | Lenguaje principal |
| **Spring Boot** | 4.0.0 | Framework web |
| **Spring Data JPA** | Incluida | Persistencia |
| **Hibernate** | 7.1.8 | ORM |
| **H2 Database** | 2.4.240 | BD en memoria |
| **Lombok** | Incluida | Reduce boilerplate |
| **springdoc-openapi** | 2.0.2 | Swagger/OpenAPI |
| **JUnit 5** | Incluida | Testing |
| **Mockito** | Incluida | Mock objects |
| **Maven** | 3.x+ | Build tool |

---

## 📝 JSON de Datos Iniciales

El archivo `/src/main/resources/data/init-data.json` contiene:

```json
{
  "roles": [ {...}, {...} ],
  "fragments": [ {...}, {...} ],
  "laws": [ {...}, {...} ],
  "memes": [ {...}, {...} ]
}
```

Este archivo se carga **automáticamente** al iniciar la aplicación gracias a `DataLoader` (CommandLineRunner).

---

## 🎮 Roles Soportados

- **dev** - Desarrollador
- **qa** - Quality Assurance
- **devops** - DevOps Engineer
- **pm** - Product Manager
- **sre** - Site Reliability Engineer

Cada rol tiene sus propias excusas, leyes y memes asociados.

---

## ⚙️ Configuración

### application.properties
```properties
spring.application.name=excuses-api
spring.datasource.url=jdbc:h2:mem:excusesdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## 🚨 Troubleshooting

### ERROR: "No provider found"
```
java.lang.ClassNotFoundException: org.springframework.boot.autoconfigure.hateoas.HateoasProperties
```
**Solución**: Asegurar que `spring-boot-starter-data-rest` NO esté en el pom.xml (usamos solo REST Controller)

### ERROR: "Port already in use"
```bash
# Cambiar puerto en application.properties
server.port=8081
```

### ERROR: "H2 database not found"
```
# Verificar que init-data.json esté en:
src/main/resources/data/init-data.json
```

---

## 📚 Referencias

- [Alistair Cockburn - Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Springdoc OpenAPI](https://springdoc.org/)
- [H2 Database](https://www.h2database.com/)
- [PlantUML Syntax](https://plantuml.com/es/)

---

## 🎯 Niveles de Completitud

### Level Mojarrita ✅
- ✅ API funcional + Swagger
- ✅ Generador de excusas coherente y reproducible
- ✅ Persistencia simple
- ✅ Tests mínimos
- ✅ Código limpio

### Level Delfín ✅
- ✅ Calidad del diseño (Hexagonal Architecture)
- ✅ Patrones de diseño aplicados
- ✅ Clean code + Conventional commits
- ✅ DTOs y separación de responsabilidades

### Level Shark ✅
- ✅ Cobertura de tests unitarios
- ✅ Sin warnings en compilación
- ✅ Diagramas UML (Clases, Secuencia, Componentes)
- ✅ Tests con Mockito

### Level White Shark 🎯 (En progreso)
- ⏳ Docker (Dockerfile + docker-compose)
- ⏳ Tests de integración con RestAssured
- ✅ Arquitectura Hexagonal

### Level Megalodon 🔮
- ⏳ AI para componer excusas dinámicas
- ⏳ ML para generar nuevas excusas basadas en patrones

---

## 📞 Contacto & Soporte

Para dudas, bugs, o sugerencias sobre este proyecto, referirse a la documentación en `/docs/`.

---

## 🦈 ¡ÉXITO SHARK! 🦈

Recordá:
- La creatividad suma ✨
- El humor suma más 😄
- Si algo sale mal, ¡tenés una API completa para explicarlo! 📡

**¡Que disfrutes la API!** 🚀💻

---

**Proyecto desarrollado con ❤️ y ☕ por Java Sharks Challenge**

*"En arquitectura hexagonal confiamos, en los tests creemos, y en el código limpio nos convertimos."* 🦈💎
