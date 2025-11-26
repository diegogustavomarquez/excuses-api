# Arquitectura Hexagonal - Excuses API

## 📋 Descripción

Este proyecto implementa una **Arquitectura Hexagonal** (también conocida como Puertos y Adaptadores) con Spring Boot 4.0, Base de datos H2 en memoria y JPA para la persistencia.

## 🏗️ Estructura del Proyecto

```
src/main/java/com/accenture/concept/excuses_api/
├── domain/                          # Capa de Dominio (Núcleo del negocio)
│   ├── model/
│   │   └── Excuse.java             # Entidad de dominio
│   ├── port/
│   │   └── ExcuseRepositoryPort.java # Puerto de salida (contrato)
│   └── service/
│       └── ExcuseService.java       # Servicio de dominio
│
├── application/                     # Capa de Aplicación
│   ├── dto/
│   │   └── ExcuseDTO.java          # Data Transfer Object
│   └── service/
│       └── ExcuseApplicationService.java  # Orquestador de servicios
│
├── adapter/                         # Adaptadores (Puertos Implementados)
│   ├── in/                          # Adaptadores de Entrada
│   │   └── web/
│   │       └── ExcuseController.java  # API REST Controller
│   └── out/                         # Adaptadores de Salida
│       └── persistence/
│           ├── ExcuseEntity.java           # Entidad JPA
│           ├── ExcuseJpaRepository.java    # Repositorio Spring Data JPA
│           └── ExcusePersistenceAdapter.java # Implementación del puerto
│
└── config/
    └── HexagonalConfig.java         # Configuración Spring
```

## 🔄 Flujo de la Arquitectura

```
HTTP Request
    ↓
[ExcuseController] (Adapter In - Web)
    ↓
[ExcuseApplicationService] (Application)
    ↓
[ExcuseService] (Domain)
    ↓
[ExcuseRepositoryPort] (Domain Port - Interface)
    ↓
[ExcusePersistenceAdapter] (Adapter Out - Implementación del Puerto)
    ↓
[ExcuseEntity] (JPA Entity)
    ↓
[H2 Database]
```

## 📦 Componentes Principales

### Domain (Núcleo del Negocio)
- **Excuse.java**: Modelo de dominio que representa una excusa
- **ExcuseRepositoryPort.java**: Puerto que define el contrato de persistencia
- **ExcuseService.java**: Servicio de dominio con la lógica de negocio

### Application (Orquestación)
- **ExcuseDTO.java**: Objeto de transferencia de datos
- **ExcuseApplicationService.java**: Orquesta las operaciones entre puertos y adaptadores

### Adapters (Implementaciones)
- **ExcuseController.java**: Expositor de API REST
- **ExcusePersistenceAdapter.java**: Implementación del puerto de repositorio
- **ExcuseEntity.java**: Entidad JPA para persistencia
- **ExcuseJpaRepository.java**: Repositorio Spring Data JPA

## 🚀 Endpoints de la API

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/v1/excuses` | Crear una nueva excusa |
| GET | `/api/v1/excuses` | Obtener todas las excusas |
| GET | `/api/v1/excuses/{id}` | Obtener excusa por ID |
| GET | `/api/v1/excuses/category/{category}` | Obtener excusas por categoría |
| DELETE | `/api/v1/excuses/{id}` | Eliminar una excusa |

## 💾 Base de Datos H2

### Configuración
- **URL**: `jdbc:h2:mem:excusesdb`
- **Usuario**: `sa`
- **Contraseña**: (vacía)
- **DDL Auto**: `create-drop` (crea y elimina tablas en cada ejecución)

### Propiedades Configuradas
```properties
spring.datasource.url=jdbc:h2:mem:excusesdb
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## 🔑 Ventajas de la Arquitectura Hexagonal

✅ **Independencia de Framework**: La lógica de negocio no depende de Spring
✅ **Testeable**: Fácil crear tests sin dependencias externas
✅ **Mantenible**: Separación clara de responsabilidades
✅ **Escalable**: Fácil agregar nuevos adaptadores
✅ **Flexible**: Cambiar detalles técnicos sin afectar el dominio

## 📝 Ejemplo de Uso

```bash
# Crear una excusa
curl -X POST http://localhost:8080/api/v1/excuses \
  -H "Content-Type: application/json" \
  -d '{"text":"Mi perro se comió los deberes","category":"escuela","active":true}'

# Obtener todas las excusas
curl http://localhost:8080/api/v1/excuses

# Obtener por categoría
curl http://localhost:8080/api/v1/excuses/category/escuela

# Obtener por ID
curl http://localhost:8080/api/v1/excuses/1

# Eliminar
curl -X DELETE http://localhost:8080/api/v1/excuses/1
```

## 🛠️ Dependencias Principales

- Spring Boot 4.0
- Spring Data JPA
- Spring Data REST
- H2 Database (en memoria)
- Lombok
- Java 21

## 📚 Recursos Adicionales

Para más información sobre Arquitectura Hexagonal, consultar:
- [Alistair Cockburn - Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)
- [Spring Boot & Hexagonal Architecture](https://spring.io/)
