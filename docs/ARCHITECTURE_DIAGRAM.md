# Diagrama de Arquitectura Hexagonal - Excuses API

## 🏛️ Arquitectura General del Sistema

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                         EXCUSES API - HEXAGONAL ARCHITECTURE                │
└─────────────────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────┐
│                          PRESENTATION LAYER (HTTP)                          │
├─────────────────────────────────────────────────────────────────────────────┤
│  ExcuseController                                                            │
│  ├─ GET /excuses       → Lista todas las excusas                            │
│  ├─ POST /excuses      → Crea nueva excusa                                  │
│  ├─ GET /generate      → Genera excusa aleatoria                            │
│  └─ GET /actuator/health → Health check                                     │
└─────────────────────────────────────────────────────────────────────────────┘
                                     ↓
┌─────────────────────────────────────────────────────────────────────────────┐
│                          APPLICATION LAYER (Spring)                         │
├─────────────────────────────────────────────────────────────────────────────┤
│  ExcusesApiApplication (Main)                                               │
│  HexagonalConfig (Bean Configuration)                                       │
└─────────────────────────────────────────────────────────────────────────────┘
                                     ↓
┌─────────────────────────────────────────────────────────────────────────────┐
│                          DOMAIN LAYER (Core Business)                       │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  Domain Models:           Domain Ports (Interfaces):                       │
│  ├─ Excuse               ├─ ExcuseRepositoryPort                           │
│  ├─ ExcuseFragment       ├─ ExcuseFragmentRepositoryPort                   │
│  ├─ Law                  ├─ LawRepositoryPort                              │
│  ├─ Meme                 ├─ MemeRepositoryPort                             │
│  └─ Role                 └─ RoleRepositoryPort                             │
│                                                                              │
│  Domain Services:                                                            │
│  ├─ ExcuseService          (implements ExcuseRepositoryPort)                │
│  └─ ExcuseGeneratorService (uses Fragment/Law/Meme ports)                  │
│                                                                              │
│  💡 DOMAIN es INDEPENDIENTE de IMPLEMENTACIÓN TÉCNICA                      │
│     (No conoce Spring Data, JPA, ni SQL)                                    │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
                                     ↓
┌─────────────────────────────────────────────────────────────────────────────┐
│                    ADAPTER LAYER (OUTPUT/PERSISTENCE)                       │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  adapter/out/persistence/ (Hexagonal Adapters)                             │
│  │                                                                           │
│  ├─ adapter/              ← Implementa Domain Ports                         │
│  │  ├─ ExcusePersistenceAdapter                                            │
│  │  ├─ ExcuseFragmentPersistenceAdapter                                    │
│  │  ├─ LawPersistenceAdapter                                               │
│  │  ├─ MemePersistenceAdapter                                              │
│  │  └─ RolePersistenceAdapter                                              │
│  │     (Mapean Domain Models ↔ JPA Entities)                              │
│  │                                                                           │
│  ├─ repository/           ← Spring Data JPA Interfaces                      │
│  │  ├─ ExcuseJpaRepository                                                 │
│  │  ├─ ExcuseFragmentJpaRepository                                         │
│  │  ├─ LawJpaRepository                                                    │
│  │  ├─ MemeJpaRepository                                                   │
│  │  └─ RoleJpaRepository                                                   │
│  │                                                                           │
│  ├─ entity/               ← JPA Entity Definitions                          │
│  │  ├─ ExcuseEntity (@Entity table=excuses)                               │
│  │  ├─ ExcuseFragmentEntity (@Entity table=excuse_fragments)              │
│  │  ├─ LawEntity (@Entity table=laws)                                     │
│  │  ├─ MemeEntity (@Entity table=memes)                                   │
│  │  └─ RoleEntity (@Entity table=roles)                                   │
│  │                                                                           │
│  └─ DataLoader.java      ← Initializes data on startup                    │
│                                                                              │
│  🔄 FLUJO DE DEPENDENCIAS:                                                 │
│     adapter/ → repository/ → entity/                                        │
│     adapter/ → entity/                                                      │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
                                     ↓
┌─────────────────────────────────────────────────────────────────────────────┐
│                      INFRASTRUCTURE LAYER (Database)                        │
├─────────────────────────────────────────────────────────────────────────────┤
│  Spring Data JPA + Hibernate                                                │
│  H2 Database (In-Memory, JDBC: jdbc:h2:mem:excusesdb)                       │
│                                                                              │
│  Tables:                                                                     │
│  ├─ excuses           (id, text, category, active)                          │
│  ├─ excuse_fragments  (id, causa, consecuencia, contexto, recomendacion)  │
│  ├─ laws              (id, text, role, source, tags, active)               │
│  ├─ memes             (id, text, role, tags, active)                       │
│  └─ roles             (id, name, description)                              │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 🔗 Flujo de Interacción

### Caso 1: GET /excuses

```
┌──────────────────────────────────────────────────────────────────┐
│ 1. HTTP Request: GET /excuses                                    │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 2. ExcuseController.listExcuses()                               │
│    (Presentation Layer)                                          │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 3. ExcuseService.findAll()                                       │
│    (Domain Layer - uses ExcuseRepositoryPort)                   │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 4. ExcusePersistenceAdapter.findAll()                            │
│    (Adapter Layer - implements ExcuseRepositoryPort)            │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 5. ExcuseJpaRepository.findAll()                                 │
│    (Repository Layer - Spring Data)                              │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 6. SQL Query: SELECT * FROM excuses WHERE active = true          │
│    (Infrastructure - H2 Database)                                │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 7. ExcuseEntity[] result from DB                                 │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 8. ExcusePersistenceAdapter.mapToDomain()                        │
│    ExcuseEntity → Excuse (Domain Model)                          │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 9. Return List<Excuse> to Controller                             │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 10. HTTP Response: 200 OK + JSON payload                         │
└──────────────────────────────────────────────────────────────────┘
```

### Caso 2: GET /generate (Generar Excusa Aleatoria)

```
┌──────────────────────────────────────────────────────────────────┐
│ 1. HTTP Request: GET /generate                                   │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 2. ExcuseController.generateExcuse()                             │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 3. ExcuseGeneratorService.generate()                             │
│    (Domain Layer - uses 3 Ports)                                 │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ├─→ ExcuseFragmentRepositoryPort.random()
             │   └─→ ExcuseFragmentPersistenceAdapter
             │       └─→ ExcuseFragmentJpaRepository
             │           └─→ DB: SELECT * FROM excuse_fragments
             │
             ├─→ LawRepositoryPort.random()
             │   └─→ LawPersistenceAdapter
             │       └─→ LawJpaRepository
             │           └─→ DB: SELECT * FROM laws
             │
             └─→ MemeRepositoryPort.random()
                 └─→ MemePersistenceAdapter
                     └─→ MemeJpaRepository
                         └─→ DB: SELECT * FROM memes
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 4. ExcuseGeneratorService.compose()                              │
│    (Builds Excuse from fragments + law + meme)                  │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 5. Save generated Excuse via ExcuseRepositoryPort                │
│    └─→ ExcusePersistenceAdapter.save()                          │
│        └─→ ExcuseJpaRepository.save()                           │
│            └─→ DB: INSERT INTO excuses                           │
└────────────┬─────────────────────────────────────────────────────┘
             │
             ↓
┌──────────────────────────────────────────────────────────────────┐
│ 6. Return generated Excuse as JSON                               │
└──────────────────────────────────────────────────────────────────┘
```

---

## 🧬 Estructura de Clases: Entity ↔ Repository ↔ Adapter

```
┌─ ENTITY LAYER ─────────────────────────────────────────────────┐
│                                                                 │
│  @Entity                                                        │
│  @Table(name = "excuses")                                      │
│  public class ExcuseEntity {                                   │
│    @Id @GeneratedValue                                         │
│    private Long id;                                            │
│    private String text;                                        │
│    private String category;                                    │
│    private Boolean active;                                     │
│  }                                                              │
│                                                                 │
│  Package: com.accenture...adapter.out.persistence.entity      │
│  Responsibility: JPA Mapping ONLY                              │
│  Dependencies: JPA, Lombok                                     │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
                            ↑
                            │ Uses
                            │
┌─ REPOSITORY LAYER ─────────────────────────────────────────────┐
│                                                                 │
│  public interface ExcuseJpaRepository                           │
│    extends JpaRepository<ExcuseEntity, Long> {                 │
│                                                                 │
│    List<ExcuseEntity> findByActive(Boolean active);            │
│    Optional<ExcuseEntity> findById(Long id);                   │
│    // Spring Data provides: save, delete, findAll, etc.       │
│  }                                                              │
│                                                                 │
│  Package: com.accenture...adapter.out.persistence.repository  │
│  Responsibility: Data Access Interface ONLY                    │
│  Dependencies: Spring Data, Entity                             │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
                            ↑
                            │ Uses
                            │
┌─ ADAPTER LAYER ────────────────────────────────────────────────┐
│                                                                 │
│  @Repository                                                    │
│  @RequiredArgsConstructor                                      │
│  public class ExcusePersistenceAdapter                         │
│    implements ExcuseRepositoryPort {                           │
│                                                                 │
│    private final ExcuseJpaRepository repository;               │
│                                                                 │
│    @Override                                                    │
│    public List<Excuse> findAll() {                             │
│      return repository.findAll()                               │
│        .stream()                                                │
│        .map(this::mapToDomain)                                 │
│        .collect(toList());                                     │
│    }                                                            │
│                                                                 │
│    private Excuse mapToDomain(ExcuseEntity entity) {           │
│      return Excuse.builder()                                   │
│        .id(entity.getId())                                     │
│        .text(entity.getText())                                 │
│        .category(entity.getCategory())                         │
│        .active(entity.getActive())                             │
│        .build();                                               │
│    }                                                            │
│  }                                                              │
│                                                                 │
│  Package: com.accenture...adapter.out.persistence.adapter     │
│  Responsibility: Implement Domain Port using Repository        │
│  Dependencies: Repository, Entity, Domain Port                 │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
                            ↑
                            │ Implements
                            │
┌─ DOMAIN PORT LAYER ────────────────────────────────────────────┐
│                                                                 │
│  public interface ExcuseRepositoryPort {                       │
│    List<Excuse> findAll();                                     │
│    Optional<Excuse> findById(Long id);                         │
│    Excuse save(Excuse excuse);                                 │
│    void delete(Long id);                                       │
│  }                                                              │
│                                                                 │
│  Package: com.accenture...domain.port                          │
│  Responsibility: Contract definition                           │
│  Dependencies: Domain Model (Excuse)                           │
│  💡 DOMAIN doesn't know about persistence!                     │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

---

## 📊 Matriz de Responsabilidades

```
┌──────────────┬──────────────────┬──────────────┬──────────────────┐
│ Component    │ Technology Known │ Imports From │ Imported By      │
├──────────────┼──────────────────┼──────────────┼──────────────────┤
│ entity/      │ JPA, Hibernate   │ None         │ repository/      │
│              │ Lombok           │ (Pure POJO)  │ adapter/         │
│              │                  │              │ DataLoader       │
├──────────────┼──────────────────┼──────────────┼──────────────────┤
│ repository/  │ Spring Data      │ entity/      │ adapter/         │
│              │ JPA              │ (Interfaces) │ DataLoader       │
│              │                  │              │                  │
├──────────────┼──────────────────┼──────────────┼──────────────────┤
│ adapter/     │ Spring           │ repository/  │ Spring Config    │
│              │ Dependency Inj.  │ entity/      │ (via Port)       │
│              │                  │ Domain Port  │                  │
├──────────────┼──────────────────┼──────────────┼──────────────────┤
│ DataLoader   │ Spring Boot      │ repository/  │ Spring Auto-     │
│              │ Jackson          │ entity/      │ Config           │
│              │ File I/O         │              │                  │
├──────────────┼──────────────────┼──────────────┼──────────────────┤
│ Domain Port  │ None (Interface) │ Domain Model │ adapter/         │
│              │ (Technology      │ only         │ Domain Service   │
│              │ Agnostic)        │              │                  │
└──────────────┴──────────────────┴──────────────┴──────────────────┘
```

---

## 🎯 Principios Hexagonales Implementados

```
┌──────────────────────────────────────────────────────────────────┐
│                     HEXAGONAL PRINCIPLES                         │
├──────────────────────────────────────────────────────────────────┤
│                                                                   │
│ 1. DOMAIN INDEPENDENCE ✅                                        │
│    └─ Domain models no conocen Spring, JPA, ni SQL              │
│       Ubicación: domain/model/, domain/service/                 │
│       Imports: Solo domain.port, domain.model                   │
│                                                                   │
│ 2. PORT DEFINITION ✅                                            │
│    └─ Interfaces definen contratos                              │
│       Ubicación: domain/port/                                   │
│       Ejemplo: ExcuseRepositoryPort, LawRepositoryPort          │
│                                                                   │
│ 3. ADAPTER IMPLEMENTATION ✅                                     │
│    └─ Adapters implementan Ports                                │
│       Ubicación: adapter/out/persistence/adapter/               │
│       Ejemplo: ExcusePersistenceAdapter impl Port              │
│                                                                   │
│ 4. TECHNOLOGY ISOLATION ✅                                       │
│    └─ Tecnologías confinadas a adapters                        │
│       entity/ = JPA details                                     │
│       repository/ = Spring Data details                         │
│       Cambio de DB no afecta domain                             │
│                                                                   │
│ 5. DEPENDENCY INVERSION ✅                                       │
│    └─ Domain define Ports                                       │
│       Adapters implementan Ports                                │
│       Controller usa Ports (inyectadas)                         │
│                                                                   │
│ 6. LAYERING ✅                                                   │
│    └─ Capas claramente definidas                               │
│       Presentation → Domain → Adapter → Infrastructure         │
│       Flujo: adentro hacia afuera                              │
│                                                                   │
└──────────────────────────────────────────────────────────────────┘
```

---

## 🔐 Garantías de Arquitectura

```
┌──────────────────────────────────────────────────────────────────┐
│            WHAT CAN CHANGE WITHOUT AFFECTING DOMAIN              │
├──────────────────────────────────────────────────────────────────┤
│                                                                   │
│ ✅ Database → PostgreSQL, MySQL, Oracle, MongoDB                │
│    (Solo cambiar entity/, repository/, adapter/)                │
│                                                                   │
│ ✅ ORM → Hibernate, EclipseLink, OpenJPA                         │
│    (Solo cambiar entity/, repository/, adapter/)                │
│                                                                   │
│ ✅ Spring Data → Querydsl, jOOQ, native SQL                      │
│    (Solo cambiar repository/, adapter/)                         │
│                                                                   │
│ ✅ REST Framework → Spring MVC, WebFlux, Quarkus                │
│    (Cambiar controller, pero domain igual)                      │
│                                                                   │
│ ✅ Messaging → REST, gRPC, SOAP, GraphQL                         │
│    (Adapter pattern es flexible)                                │
│                                                                   │
│ ❌ Domain Logic → Cambios controlados                           │
│    (Afecta tests, pero estructura igual)                        │
│                                                                   │
└──────────────────────────────────────────────────────────────────┘
```

---

## 📈 Escalabilidad de la Estructura

```
Hoy (Current):
└─ adapter/out/persistence/
   ├─ entity/       (5 files)
   ├─ repository/   (5 files)
   └─ adapter/      (5 files)

Mañana (Escalable):
└─ adapter/out/
   ├─ persistence/
   │  ├─ entity/       (10+ files)
   │  ├─ repository/   (10+ files)
   │  └─ adapter/      (10+ files)
   │
   ├─ cache/
   │  ├─ entity/
   │  ├─ repository/
   │  └─ adapter/
   │
   ├─ messaging/
   │  └─ adapter/
   │
   └─ external-api/
      └─ adapter/

Estructura escalable = Agregar adapters sin cambiar existing
```

---

**Última Actualización**: 2025-11-25  
**Status**: ✅ PRODUCTION READY WITH HEXAGONAL ARCHITECTURE
