# 🏥 Spring Boot Actuator - Health Endpoint

## Cambios Realizados

Se ha migrado el endpoint de health manual a **Spring Boot Actuator**, que proporciona un sistema de health check profesional y completo.

### ✅ Cambios Implementados

1. **Agregada dependencia** `spring-boot-starter-actuator` al `pom.xml`
2. **Configurado Actuator** en `application.properties`:
   ```properties
   management.endpoints.web.exposure.include=health
   management.endpoint.health.show-details=always
   management.endpoint.health.show-components=when-authorized
   ```
3. **Eliminado** endpoint custom `/health` del `ExcuseController`
4. **Eliminada** clase `HealthResponse.java`

---

## 🌐 Acceso al Endpoint

### URL
```
GET /actuator/health
```

### Ejemplo con cURL
```bash
curl http://localhost:8080/actuator/health
```

---

## 📋 Respuesta Esperada

```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP",
      "details": {
        "database": "H2",
        "hello": 1
      }
    },
    "diskSpace": {
      "status": "UP",
      "details": {
        "total": 536870912000,
        "free": 123456789000,
        "threshold": 10485760,
        "exists": true
      }
    },
    "livenessState": {
      "status": "UP"
    },
    "readinessState": {
      "status": "UP"
    }
  }
}
```

---

## 🔍 Información Incluida

El health check de Actuator proporciona automáticamente:

### Status Principal
- `UP` - Aplicación funcionando correctamente
- `DOWN` - Problemas detectados
- `OUT_OF_SERVICE` - Servicio deshabilitado
- `UNKNOWN` - Estado indeterminado

### Componentes Monitoreados
- **Database** - Estado de la conexión H2
- **Disk Space** - Espacio en disco disponible
- **Liveness** - Proceso está en ejecución
- **Readiness** - Aplicación lista para recibir tráfico

---

## 🛠️ Configuración Detallada

### Management Properties
```properties
# Habilitar endpoint health
management.endpoints.web.exposure.include=health

# Mostrar detalles siempre
management.endpoint.health.show-details=always

# Mostrar componentes (con autorización)
management.endpoint.health.show-components=when-authorized
```

### Opciones de `show-details`
- `never` - No mostrar detalles
- `when-authorized` - Solo si está autorizado
- `always` - Mostrar siempre

---

## 🎯 Ventajas de Actuator

✅ **Profesional** - Estándar Spring Boot  
✅ **Completo** - Monitorea DB, disk, memoria  
✅ **Escalable** - Agregar más health indicators fácilmente  
✅ **Seguro** - Soporte para autorización  
✅ **Observable** - Integra con herramientas de monitoreo  

---

## 📊 Comparación

### Antes (Custom)
```java
GET /api/v1/excuses/health
```
Respuesta:
```json
{
  "status": "OK",
  "message": "Excuses API is running"
}
```

### Ahora (Actuator - Profesional)
```java
GET /actuator/health
```
Respuesta: Información completa del sistema

---

## 🚀 Cómo Probar

### 1. Ejecutar la aplicación
```bash
java -jar target/excuses-api-0.0.1-SNAPSHOT.jar
```

### 2. Hacer request al health endpoint
```bash
curl http://localhost:8080/actuator/health
```

### 3. Verificar respuesta
```json
{
  "status": "UP",
  "components": {
    "db": { "status": "UP", ... },
    ...
  }
}
```

---

## 🔌 Otros Endpoints Disponibles (Opcional)

Si quieres agregar más endpoints de Actuator en el futuro:

```properties
# Agregar más endpoints
management.endpoints.web.exposure.include=health,info,metrics,env

# Endpoints populares:
# - /actuator/info       - Info de aplicación
# - /actuator/metrics    - Métricas de performance
# - /actuator/env        - Variables de entorno
# - /actuator/beans      - Beans registrados
# - /actuator/threaddump - Thread dump
```

---

## ✅ Estado Actual

- ✅ Actuator configurado
- ✅ Health endpoint funcional
- ✅ Base de datos monitorizada
- ✅ Tests pasando (7/7)
- ✅ Compilación limpia (0 warnings)

---

**Cambio completado**: Spring Boot Actuator reemplaza el endpoint custom de health con un sistema profesional y extensible. 🎉

