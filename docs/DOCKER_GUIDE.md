# Excuses API - Guía de Dockerización

## 📦 Descripción

La aplicación `excuses-api` está completamente dockerizada con un **multi-stage Dockerfile** optimizado para producción usando Alpine Linux y Eclipse Temurin Java 21 JRE.

## 🏗️ Arquitectura Docker

### Dockerfile Multi-Stage

```
Stage 1: Builder (eclipse-temurin:21-jdk-alpine)
├── Compila el código fuente
├── Ejecuta tests
└── Genera JAR empaquetado

Stage 2: Runtime (eclipse-temurin:21-jre-alpine)
├── Base image ligero (solo JRE)
├── Usuario no-root para seguridad
├── Health checks automáticos
└── Variables de entorno configuradas
```

## 🐳 Construcción de la Imagen Docker

### Prerequisitos
- Docker 20.10+
- Maven 3.8+ (o usar `mvnw`)
- Java 21+ (solo para build local)

### Pasos de construcción

**Opción 1: Build desde el repositorio**

```bash
cd d:\microservices\saga\excuses-api

# Build de la imagen
docker build -t excuses-api:0.0.1-SNAPSHOT .
docker build -t excuses-api:latest .

# Listar imágenes
docker images | grep excuses-api
```

**Opción 2: Especificar plataforma para cross-compilation**

```bash
# Para sistemas AMD64 (Linux servers)
docker build --platform linux/amd64 -t excuses-api:0.0.1-SNAPSHOT .

# Para sistemas ARM64 (Apple Silicon, etc.)
docker build --platform linux/arm64 -t excuses-api:0.0.1-SNAPSHOT .
```

## ▶️ Ejecutar el Contenedor

### Run básico

```bash
docker run -d \
  --name excuses-api \
  -p 8080:8080 \
  excuses-api:latest
```

### Run con variables de entorno

```bash
docker run -d \
  --name excuses-api \
  -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=docker \
  -e JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC" \
  excuses-api:latest
```

### Run con límites de recursos

```bash
docker run -d \
  --name excuses-api \
  --memory="512m" \
  --memory-swap="512m" \
  --cpus="1.5" \
  -p 8080:8080 \
  excuses-api:latest
```

### Verificar que el contenedor está corriendo

```bash
# Listar contenedores
docker ps | grep excuses-api

# Ver logs
docker logs -f excuses-api

# Ver estadísticas
docker stats excuses-api

# Ejecutar health check
curl http://localhost:8080/actuator/health

# Probar API
curl http://localhost:8080/api/v1/excuses/random?role=dev
```

## 📊 Verificación del Contenedor

### Health Check

La imagen incluye health check automático:

```bash
# El contenedor verifica salud cada 30 segundos
# GET /actuator/health - debe retornar 200 OK
docker ps --format "table {{.Names}}\t{{.Status}}"
```

Expected output:
```
NAMES           STATUS
excuses-api     Up X seconds (healthy)
```

### Logs del contenedor

```bash
docker logs excuses-api

# Últimas 50 líneas
docker logs --tail 50 excuses-api

# Follow logs en tiempo real
docker logs -f excuses-api
```

### Inspeccionando el contenedor

```bash
# Ver detalles de configuración
docker inspect excuses-api | grep -E "Image|Hostname|ExposedPorts"

# Obtener IP del contenedor
docker inspect -f '{{range .NetworkSettings.Networks}}{{.IPAddress}}{{end}}' excuses-api

# Acceder al shell del contenedor
docker exec -it excuses-api sh
```

## 🔍 Acceder a Endpoints desde Contenedor

### Swagger/OpenAPI Documentation

```bash
curl http://localhost:8080/v3/api-docs
# O abrir en navegador:
# http://localhost:8080/swagger-ui.html
```

### Endpoints Disponibles

```bash
# Excusa aleatoria simple
curl "http://localhost:8080/api/v1/excuses/random?role=dev"

# Excusa con meme
curl "http://localhost:8080/api/v1/excuses/random/with-meme?role=dev"

# Excusa con ley
curl "http://localhost:8080/api/v1/excuses/random/with-law?role=dev"

# ULTRA: Excusa + Meme + Ley
curl "http://localhost:8080/api/v1/excuses/ultra?role=dev"

# Excusa del día
curl "http://localhost:8080/api/v1/excuses/daily?role=dev"

# Ley del día
curl "http://localhost:8080/api/v1/excuses/daily/law?role=dev"

# Meme del día
curl "http://localhost:8080/api/v1/excuses/daily/meme?role=dev"

# Excusa con seed reproducible
curl "http://localhost:8080/api/v1/excuses/random/seed/12345?role=dev"

# Excusa específica para un rol
curl "http://localhost:8080/api/v1/excuses/role/qa"
```

## 🧹 Limpieza de Docker

```bash
# Detener contenedor
docker stop excuses-api

# Remover contenedor
docker rm excuses-api

# Remover imagen
docker rmi excuses-api:latest
docker rmi excuses-api:0.0.1-SNAPSHOT

# Limpieza completa (contenedores + imágenes no utilizadas)
docker system prune -a
docker volume prune
```

## 🚀 Docker Compose (Opcional)

Crear archivo `docker-compose.yml`:

```yaml
version: '3.8'

services:
  excuses-api:
    build:
      context: .
      dockerfile: Dockerfile
      args:
        - BUILDKIT_INLINE_CACHE=1
    image: excuses-api:latest
    container_name: excuses-api
    ports:
      - "8080:8080"
    environment:
      SPRING_PROFILES_ACTIVE: docker
      JAVA_OPTS: "-Xms256m -Xmx512m -XX:+UseG1GC"
    healthcheck:
      test: ["CMD", "wget", "--no-verbose", "--tries=1", "--spider", "http://localhost:8080/actuator/health"]
      interval: 30s
      timeout: 3s
      retries: 3
      start_period: 10s
    restart: unless-stopped
    networks:
      - excuses-network

networks:
  excuses-network:
    driver: bridge
```

**Usar Docker Compose:**

```bash
# Start
docker-compose up -d

# Stop
docker-compose down

# Logs
docker-compose logs -f excuses-api
```

## 📋 Especificaciones Técnicas

### Imagen Docker

| Aspecto | Valor |
|--------|-------|
| **Base Image** | `eclipse-temurin:21-jre-alpine` |
| **OS** | Alpine Linux 3.x |
| **Java Version** | Eclipse Temurin 21 JRE |
| **Tamaño Imagen** | ~250 MB (multi-stage) |
| **Usuario** | appuser (non-root, UID:1000) |
| **Puerto** | 8080/tcp |

### Runtime Configuration

| Parámetro | Valor |
|-----------|-------|
| **Min Memory** | 256 MB |
| **Max Memory** | 512 MB |
| **GC Algorithm** | G1GC |
| **GC Pause** | 200 ms max |
| **Health Check** | /actuator/health (30s interval) |
| **Profile** | docker |

### Base de Datos

- **Type**: H2 In-Memory
- **Initialization**: DataLoader al startup
- **Data Persistence**: Ninguna (reinicia con contenedor)
- **Connection Pool**: HikariCP (default)

## ⚠️ Consideraciones de Producción

### Persistencia de Datos

Por defecto, H2 es en-memoria y se pierde al reiniciar. Para persistencia:

```bash
# Con volumen persistente
docker run -d \
  --name excuses-api \
  -p 8080:8080 \
  -v excuses-data:/app/data \
  excuses-api:latest
```

Modificar `application.properties`:
```properties
spring.datasource.url=jdbc:h2:file:/app/data/excusesdb
```

### Scaling Horizontal

Para múltiples instancias con carga compartida:

```yaml
version: '3.8'
services:
  excuses-api-1:
    image: excuses-api:latest
    ports:
      - "8080:8080"
  excuses-api-2:
    image: excuses-api:latest
    ports:
      - "8081:8080"
  excuses-api-3:
    image: excuses-api:latest
    ports:
      - "8082:8080"
  
  nginx-lb:
    image: nginx:alpine
    ports:
      - "80:80"
    volumes:
      - ./nginx.conf:/etc/nginx/nginx.conf:ro
```

### Seguridad

✅ Usuario no-root (appuser)  
✅ Arquitectura multi-stage (sin herramientas de build en runtime)  
✅ Alpine Linux (superficie de ataque minimizada)  
✅ Health checks integrados  
❓ HTTPS/TLS: Usar reverse proxy (nginx, Kubernetes ingress, etc.)

## 📖 Referencias

- [Dockerfile Documentation](https://docs.docker.com/engine/reference/builder/)
- [Eclipse Temurin Images](https://hub.docker.com/_/eclipse-temurin)
- [Alpine Linux](https://hub.docker.com/_/alpine)
- [Spring Boot Docker](https://spring.io/guides/gs/spring-boot-docker/)
