# ⚡ Quick Reference - Excuses API

## 🚀 Start App (30 segundos)

```bash
cd d:\microservices\saga\excuses-api
java -jar target/excuses-api-0.0.1-SNAPSHOT.jar
```

Luego: `http://localhost:8080/swagger-ui.html`

---

## 📡 Endpoints (Cheatsheet)

### Simple
```bash
# Random excuse
curl http://localhost:8080/api/v1/excuses/random

# For specific role
curl "http://localhost:8080/api/v1/excuses/random?role=dev"
```

### With Enhancements
```bash
# + Meme
curl http://localhost:8080/api/v1/excuses/random/with-meme

# + Law
curl http://localhost:8080/api/v1/excuses/random/with-law

# + BOTH (ULTRA SHARK!)
curl http://localhost:8080/api/v1/excuses/ultra
```

### Daily (Reproducible)
```bash
curl http://localhost:8080/api/v1/excuses/daily
curl http://localhost:8080/api/v1/excuses/daily/law
curl http://localhost:8080/api/v1/excuses/daily/meme
```

### By Seed
```bash
# Same seed = same result
curl "http://localhost:8080/api/v1/excuses/random/seed/12345?role=dev"
```

### By Role
```bash
curl "http://localhost:8080/api/v1/excuses/role/dev"
curl "http://localhost:8080/api/v1/excuses/role/devops"
curl "http://localhost:8080/api/v1/excuses/role/qa"
curl "http://localhost:8080/api/v1/excuses/role/pm"
curl "http://localhost:8080/api/v1/excuses/role/sre"
```

### Health
```bash
curl http://localhost:8080/api/v1/excuses/health
```

---

## 🏗️ Build Commands

```bash
# Compile
mvnw.cmd clean compile

# Test
mvnw.cmd test

# Package JAR
mvnw.cmd clean package

# Run from IDE
mvn spring-boot:run
```

---

## 📊 Database

**H2 Console**: `http://localhost:8080/h2-console`

- **URL**: `jdbc:h2:mem:excusesdb`
- **User**: `sa`
- **Password**: (empty)

**Tables**:
- `roles` - 5 records
- `excuse_fragments` - 8 records
- `laws` - 10 records
- `memes` - 15 records
- `excuses` - legacy table

---

## 📁 Key Files

| File | Purpose |
|------|---------|
| `ExcuseController.java` | 10 REST endpoints |
| `ExcuseGeneratorService.java` | Business logic |
| `DataLoader.java` | Loads init-data.json |
| `init-data.json` | 38 initial records |
| `application.properties` | H2 config |

---

## 🧪 Test

```bash
# Run tests
mvnw.cmd test

# All 7 tests should PASS
# - 6 unit tests
# - 1 integration test
# - DataLoader verification
```

---

## 🐛 Troubleshooting

| Issue | Fix |
|-------|-----|
| **Port 8080 in use** | Kill process or use `server.port=8081` |
| **No data loading** | Check `src/main/resources/data/init-data.json` exists |
| **Compilation fails** | Run `mvnw.cmd clean` first |
| **Tests fail** | Ensure Java 21+ installed |

---

## 📚 Full Docs

- **README.md** - Complete overview
- **DEPLOYMENT.md** - Detailed deployment guide
- **HEXAGONAL_ARCHITECTURE.md** - Architecture details
- **SUMMARY.md** - Technical summary

---

## 🎯 Response Example (ULTRA)

```json
{
  "contexto": "Estábamos deployando un hotfix",
  "causa": "el token de CI/CD venció",
  "consecuencia": "tuvimos que hacer rollback",
  "recomendacion": "automatizar la rotación de secretos",
  "meme": {
    "id": 3,
    "text": "El backlog crece más rápido que la inflación.",
    "role": "pm"
  },
  "law": {
    "id": 4,
    "source": "Hofstadter",
    "text": "Todo proyecto lleva el doble del tiempo..."
  },
  "role": "dev",
  "seed": 1234567890
}
```

---

## ✅ Pre-launch Checklist

- [ ] Java 21+ installed: `java -version`
- [ ] In project directory: `cd excuses-api`
- [ ] JAR exists: `target/excuses-api-0.0.1-SNAPSHOT.jar`
- [ ] Start app: `java -jar target/...jar`
- [ ] Access Swagger: `http://localhost:8080/swagger-ui.html`
- [ ] Test endpoint: `/api/v1/excuses/health`
- [ ] Check logs for "✅ Datos iniciales cargados exitosamente"

---

## 🔗 Useful URLs

```
Swagger UI:         http://localhost:8080/swagger-ui.html
OpenAPI JSON:       http://localhost:8080/v3/api-docs
H2 Console:         http://localhost:8080/h2-console
API Base:           http://localhost:8080/api/v1/excuses
Health Check:       http://localhost:8080/api/v1/excuses/health
```

---

## 💡 Pro Tips

1. **Use Swagger UI** for testing instead of curl
2. **Same seed = same result** - great for testing
3. **Daily excuses** change once per day automatically
4. **Role filtering** narrows results to role-specific items
5. **ULTRA mode** is maximum excuse (fragment + meme + law)

---

## 🦈 Remember

- **All 10 endpoints working** ✅
- **All tests passing** ✅
- **All data loading** ✅
- **Fully documented** ✅
- **Production ready** ✅

**You're good to go, Shark!** 🦈💻

---

*Last Update: 2025-11-25*  
*Status: ✅ Ready*
