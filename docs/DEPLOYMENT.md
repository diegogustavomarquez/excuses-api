# 🚀 Guía de Deployment - Excuses API

## ⚡ Quick Start (30 segundos)

```bash
cd d:\microservices\saga\excuses-api
java -jar target/excuses-api-0.0.1-SNAPSHOT.jar
```

Luego abre en tu navegador:
```
http://localhost:8080/swagger-ui.html
```

---

## 📋 Requisitos Previos

- ✅ **Java 21+** instalado
  ```bash
  java -version
  # Output: openjdk version "21.0.x"
  ```

- ✅ **Maven 3.8.1+** (opcional, ya está empaquetado en mvnw.cmd)
  ```bash
  mvn -version
  # O usa mvnw.cmd (incluido en el proyecto)
  ```

---

## 🏗️ Pasos de Compilación

### Opción 1: Maven Wrapper (RECOMENDADO - Sin instalar Maven)

```bash
cd excuses-api
mvnw.cmd clean package
```

### Opción 2: Maven instalado globalmente

```bash
cd excuses-api
mvn clean package
```

### Output esperado:
```
BUILD SUCCESS
Time: 8.947s
Created: excuses-api-0.0.1-SNAPSHOT.jar
```

---

## ▶️ Ejecutar la Aplicación

### Opción 1: Directamente con Java (RECOMENDADO)

```bash
java -jar target/excuses-api-0.0.1-SNAPSHOT.jar
```

### Opción 2: Con Maven

```bash
mvn spring-boot:run
```

### Output esperado en la consola:

```
2025-11-25T18:03:03.543-03:00 INFO 18904 --- [excuses-api] [main] c.a.c.e.ExcusesApiApplication : Starting ExcusesApiApplication
2025-11-25T18:03:03.600-03:00 INFO 18904 --- [excuses-api] [main] c.a.c.e.a.out.persistence.DataLoader : Iniciando carga de datos iniciales...
2025-11-25T18:03:03.635-03:00 INFO 18904 --- [excuses-api] [main] c.a.c.e.a.out.persistence.DataLoader : Cargando 5 roles...
2025-11-25T18:03:03.650-03:00 INFO 18904 --- [excuses-api] [main] c.a.c.e.a.out.persistence.DataLoader : Cargando 8 fragmentos de excusas...
2025-11-25T18:03:03.666-03:00 INFO 18904 --- [excuses-api] [main] c.a.c.e.a.out.persistence.DataLoader : Cargando 10 leyes/axiomas...
2025-11-25T18:03:03.683-03:00 INFO 18904 --- [excuses-api] [main] c.a.c.e.a.out.persistence.DataLoader : Cargando 15 memes...
2025-11-25T18:03:03.683-03:00 INFO 18904 --- [excuses-api] [main] c.a.c.e.a.out.persistence.DataLoader : ✅ Datos iniciales cargados exitosamente
2025-11-25T18:03:04.234-03:00 INFO 18904 --- [excuses-api] [main] o.s.b.w.embedded.tomcat.TomcatWebServer : Tomcat started on port(s): 8080 (http)
2025-11-25T18:03:04.250-03:00 INFO 18904 --- [excuses-api] [main] c.a.c.e.ExcusesApiApplication : Started ExcusesApiApplication in 1.123s
```

✅ **Cuando veas esto, la aplicación está lista para usar.**

---

## 🌐 Acceso a la API

### 1️⃣ Swagger UI (RECOMENDADO)
```
http://localhost:8080/swagger-ui.html
```
- Interfaz visual interactiva
- Probar todos los endpoints
- Ver documentación automática

### 2️⃣ OpenAPI JSON
```
http://localhost:8080/v3/api-docs
```

### 3️⃣ Health Check
```bash
curl http://localhost:8080/api/v1/excuses/health
```

---

## 🧪 Probar Endpoints (cURL)

### Excusa Aleatoria Simple
```bash
curl http://localhost:8080/api/v1/excuses/random
```

### Excusa para un Rol específico
```bash
curl "http://localhost:8080/api/v1/excuses/random?role=dev"
curl "http://localhost:8080/api/v1/excuses/random?role=devops"
curl "http://localhost:8080/api/v1/excuses/random?role=qa"
```

### Excusa + Meme
```bash
curl http://localhost:8080/api/v1/excuses/random/with-meme
```

### Excusa + Ley
```bash
curl http://localhost:8080/api/v1/excuses/random/with-law
```

### 🔥 MODO ULTRA SHARK (Excusa + Meme + Ley)
```bash
curl http://localhost:8080/api/v1/excuses/ultra
curl "http://localhost:8080/api/v1/excuses/ultra?role=devops"
```

### Excusa con Seed Reproducible
```bash
curl "http://localhost:8080/api/v1/excuses/random/seed/12345?role=dev"
# Llamar dos veces con el mismo seed da la misma excusa
```

### Excusa del Día
```bash
curl http://localhost:8080/api/v1/excuses/daily
```

### Ley del Día
```bash
curl http://localhost:8080/api/v1/excuses/daily/law
```

### Meme del Día
```bash
curl http://localhost:8080/api/v1/excuses/daily/meme
```

### Excusa para un Rol específico (ULTRA)
```bash
curl "http://localhost:8080/api/v1/excuses/role/dev"
curl "http://localhost:8080/api/v1/excuses/role/sre"
```

---

## 📊 Respuesta Ejemplo (MODO ULTRA)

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
    "text": "Hofstadter dice que todo proyecto lleva el doble del tiempo...",
    "tags": "tiempo,estimaciones,sprints",
    "role": "dev",
    "active": true
  },
  "role": "dev",
  "seed": 1234567890
}
```

---

## 🔌 Puertos y URLs

| Componente | URL | Puerto |
|-----------|-----|--------|
| **Aplicación** | http://localhost:8080 | 8080 |
| **Swagger UI** | http://localhost:8080/swagger-ui.html | 8080 |
| **H2 Console** | http://localhost:8080/h2-console | 8080 |
| **OpenAPI Docs** | http://localhost:8080/v3/api-docs | 8080 |

---

## 💾 Base de Datos H2

### H2 Console Web
```
http://localhost:8080/h2-console
```

**Conexión:**
- JDBC URL: `jdbc:h2:mem:excusesdb`
- Usuario: `sa`
- Contraseña: (vacía)

**Tablas disponibles:**
- `excuses` - Excusas básicas (herencia del proyecto inicial)
- `excuse_fragments` - Fragmentos de excusas (8 registros)
- `laws` - Leyes/axiomas (10 registros)
- `memes` - Memes tech (15 registros)
- `roles` - Roles de usuarios (5 registros)

---

## ✅ Checklist de Verificación

- [ ] Aplicación inicia sin errores
- [ ] DataLoader carga datos automáticamente (log visible)
- [ ] Swagger UI accesible en http://localhost:8080/swagger-ui.html
- [ ] Endpoint `/api/v1/excuses/health` retorna 200
- [ ] `/api/v1/excuses/random` retorna excusa válida
- [ ] `/api/v1/excuses/ultra?role=dev` retorna excusa + meme + ley
- [ ] Mismo seed produce misma excusa (reproducibilidad)
- [ ] H2 Console muestra 5 tablas con datos precargados

---

## 🐛 Troubleshooting

### ❌ "Port 8080 already in use"

```bash
# Opción 1: Matar proceso en puerto 8080
# Windows PowerShell
Get-Process -Id (Get-NetTCPConnection -LocalPort 8080).OwningProcess | Stop-Process

# Opción 2: Cambiar puerto en application.properties
# Agregar: server.port=8081
```

### ❌ "ClassNotFoundException: org.h2.Driver"

**Causa**: Falta compilar  
**Solución**:
```bash
mvnw.cmd clean compile
mvnw.cmd clean package
```

### ❌ "init-data.json not found"

**Causa**: Falta copiar archivo a resources  
**Solución**:
```bash
# Verificar que exista:
src/main/resources/data/init-data.json
```

### ❌ "BUILD FAILURE"

```bash
# Limpiar caché Maven
mvnw.cmd clean
mvnw.cmd compile

# O si es problema de versiones
mvnw.cmd dependency:purge-local-repository
mvnw.cmd clean install
```

### ❌ "No property found for type class"

**Causa**: Mala mapeo entre entidades  
**Solución**: Verificar que todas las entidades tengan `@Entity`, `@Id`, `@GeneratedValue`

---

## 📈 Monitoreo en Vivo

Mientras corre la aplicación, puedes ver:

1. **Logs en consola**
   ```
   tail -f nombre-del-log.log
   ```

2. **H2 Console**
   - Visitar http://localhost:8080/h2-console
   - Ejecutar queries SQL

3. **Swagger Test**
   - Hacer requests desde UI de Swagger
   - Ver respuestas en tiempo real

---

## 🛑 Detener la Aplicación

```bash
# En la terminal donde corre:
Ctrl+C

# O si es proceso de fondo:
taskkill /PID <process-id>
```

---

## 📦 Crear JAR ejecutable

```bash
mvnw.cmd clean package -DskipTests

# El JAR estará en:
target/excuses-api-0.0.1-SNAPSHOT.jar
```

Para ejecutar en otra máquina:
```bash
java -jar excuses-api-0.0.1-SNAPSHOT.jar
```

---

## 🔧 Variables de Entorno Opcionales

```bash
# Puerto personalizado
java -Dserver.port=9090 -jar target/excuses-api-0.0.1-SNAPSHOT.jar

# Perfil de desarrollo con más logs
java -Dspring.profiles.active=dev -jar target/excuses-api-0.0.1-SNAPSHOT.jar

# Memoria máxima
java -Xmx512m -Xms256m -jar target/excuses-api-0.0.1-SNAPSHOT.jar
```

---

## 📚 Documentación Relacionada

- **README.md** - Descripción general del proyecto
- **HEXAGONAL_ARCHITECTURE.md** - Detalles arquitectónicos
- **docs/README_Excusas_Sharks.md** - Especificación del challenge

---

## 🚀 Próximos Pasos (Opcional)

1. **Docker**
   ```bash
   docker build -t excuses-api:1.0 .
   docker run -p 8080:8080 excuses-api:1.0
   ```

2. **Tests Integración**
   ```bash
   mvnw.cmd test
   ```

3. **Persistent Database**
   - Cambiar H2 en memoria por PostgreSQL
   - Usar `spring.jpa.hibernate.ddl-auto=validate`

---

## 📞 Soporte

Si algo no funciona:
1. Verificar logs en consola
2. Consultar H2 Console (http://localhost:8080/h2-console)
3. Revisar archivo `src/main/resources/data/init-data.json`
4. Confirmar Java 21+ instalado

---

**¡La API está lista para usar! 🚀🦈**

*"If it works in Swagger UI, it works everywhere"* ™️
