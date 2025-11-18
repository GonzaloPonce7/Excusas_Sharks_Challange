# 🚀 Excusas API - Tech Excuse REST API

Una API REST para generar excusas tech aleatorias combinando fragmentos (contexto, causa, consecuencia, recomendación) con memes y leyes/axiomas (Murphy, Hofstadter, Dilbert, DevOps Principles, etc.).

## 🎯 Objetivo

Crear un generador de excusas **reproducible** y **configurable** que permita:
- Generar excusas tech coherentes y divertidas
- Combinar fragmentos de forma controlada
- Agregar memes y leyes según preferencia
- Filtrar por rol (DEV, QA, DEVOPS, PM, etc.)
- Reproducir excusas exactas usando **seed**

## ✨ Características

### 📌 Endpoints principales

#### Generación de excusas
- `GET /api/excuses/random?seed={seed}&meme={true|false}&ley={true|false}&rol={rol}`
  - Genera una excusa aleatoria con opciones de meme y ley
  - **seed** (opcional): para reproducibilidad
  - **meme** y **ley**: flags para incluir componentes opcionales

- `GET /api/excuses/daily?meme={true|false}&ley={true|false}&rol={rol}`
  - Retorna la misma excusa para todo el día
  - Usa fecha actual como seed automáticamente

- `GET /api/excuses/role/{rol}?seed={seed}&meme=true&ley=true`
  - Excusa adaptada a un rol específico

- `GET /api/excuses/ultra?seed={seed}&rol={rol}`
  - Excusa completa: fragmentos + meme + ley + justificación

- `GET /api/excuses/meme`
  - Retorna un meme aleatorio

- `GET /api/excuses/law`
  - Retorna una ley/axioma aleatoria

#### CRUD de fragmentos
- `POST /api/fragments` - Crear fragmento
- `GET /api/fragments?tipo=CONTEXTO` - Listar fragmentos (con filtro opcional)
- `PUT /api/fragments/{id}` - Actualizar
- `DELETE /api/fragments/{id}` - Eliminar

#### CRUD de memes, leyes y roles
- `/api/memes` - CRUD de memes
- `/api/laws` - CRUD de leyes/axiomas
- `/api/roles` - CRUD de roles

#### Health check
- `GET /api/health` - Estado de la API

### 📚 Documentación
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs
- **H2 Console**: http://localhost:8080/h2-console (opcional)

## 🛠️ Stack tecnológico

- **Java 17**
- **Spring Boot 3.3.5**
- **Spring Data JPA**
- **H2 Database** (en memoria)
- **Lombok**
- **Springdoc OpenAPI / Swagger UI**
- **JUnit 5 + Mockito**
- **Maven**
- **Docker & Docker Compose**

## 📋 Requisitos previos

- Java 17+
- Maven 3.8+
- Docker (opcional, para containerización)

## 🚀 Cómo ejecutar

### 1. Opción local (Maven)

```bash
# Clonar el repositorio
git clone <repo-url>
cd Excusas_Sharks_Challange

# Compilar
mvn clean compile

# Ejecutar tests
mvn test

# Build
mvn clean package

# Ejecutar
mvn spring-boot:run
```

La API estará disponible en **http://localhost:8080**

### 2. Opción Docker

```bash
# Build de la imagen
docker build -t excusas-api:0.1.0 .

# Ejecutar contenedor
docker run -p 8080:8080 excusas-api:0.1.0
```

### 3. Opción Docker Compose

```bash
docker-compose up -d
```

Verificar estado:
```bash
docker-compose logs -f excusas-api
```

Detener:
```bash
docker-compose down
```

## 🧪 Tests

Ejecutar todos los tests:
```bash
mvn test
```

Ejecutar un test específico:
```bash
mvn test -Dtest=ExcuseServiceTest
```

### Test de reproducibilidad con seed

El test `ExcuseServiceTest.testGenerateRandomWithSameSeedProducesSameExcuse()` valida que:
- Dos excusas generadas con el **mismo seed** producen **exactamente el mismo resultado**
- Los fragmentos seleccionados son idénticos
- El texto completo es idéntico

Esto asegura reproducibilidad para propósitos de testing y demostración.

## 📊 Ejemplo de respuesta

### GET /api/excuses/ultra?seed=12345

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "texto": "Contexto: Durante la revisión de código de un viernes a la tarde. Causa: El YAML decidió interpretarse de una manera creativa. Consecuencia: Todo se derrumbó más rápido que un castillo de naipes. Recomendación: Rezar a los dioses del código y hacer un rollback silencioso",
  "contexto": {
    "id": 1,
    "tipo": "CONTEXTO",
    "texto": "Durante la revisión de código de un viernes a la tarde",
    "roleId": null
  },
  "causa": {
    "id": 6,
    "tipo": "CAUSA",
    "texto": "El YAML decidió interpretarse de una manera creativa",
    "roleId": null
  },
  "consecuencia": {
    "id": 11,
    "tipo": "CONSECUENCIA",
    "texto": "Todo se derrumbó más rápido que un castillo de naipes en un huracán",
    "roleId": null
  },
  "recomendacion": {
    "id": 16,
    "tipo": "RECOMENDACION",
    "texto": "Rezar a los dioses del código y hacer un rollback silencioso",
    "roleId": null
  },
  "meme": {
    "id": 8,
    "texto": "DevOps es la ciencia de arreglar lo que desarrollo rompió y de romper lo que andaba por casualidad.",
    "url": null,
    "roleId": null,
    "tags": "devops,humor"
  },
  "ley": {
    "id": 1,
    "nombre": "Ley de Murphy",
    "texto": "Si algo puede fallar en producción, va a fallar justo después de que te vayas a tu casa.",
    "fuente": "Murphy",
    "tags": "murphy,prod"
  },
  "seed": 12345,
  "variante": "ULTRA",
  "justificacion": "Según Ley de Murphy: Si algo puede fallar en producción, va a fallar justo después de que te vayas a tu casa."
}
```

## 📐 Arquitectura

### Estructura de paquetes
```
com.excusas/
├── model/               # Entidades JPA
├── dto/                 # DTOs para requests/responses
├── repository/          # Repositorios Spring Data JPA
├── service/             # Lógica de negocio
├── controller/          # Endpoints REST
├── config/              # Configuración (futura)
└── ExcusasApplication   # Main class
```

### Diagramas UML
- **Class Diagram**: `/docs/uml/class_diagram.puml`
- **Sequence Diagram**: `/docs/uml/sequence_excuse_generation.puml`

Visualizar:
- PlantUML Online: https://www.plantuml.com/plantuml/uml/

## 🗂️ Base de datos

### Tablas principales
- `fragments` - Fragmentos de excusas (CONTEXTO, CAUSA, CONSECUENCIA, RECOMENDACION)
- `memes` - Memes tech
- `laws` - Leyes y axiomas
- `roles` - Roles (DEV, QA, DEVOPS, PM, ARCHITECT)

### Datos iniciales
Se cargan automáticamente desde `data.sql`:
- 20 fragmentos (5 por tipo)
- 15 memes
- 7 leyes/axiomas
- 5 roles

## 🔄 Reproducibilidad con Seed

El concepto de **seed** es fundamental en esta API:

```
seed = número fijo
├─> Random(seed) produce secuencia predecible
├─> selectFragment(tipo) retorna siempre el mismo índice
├─> ExcuseResponse exactamente igual
└─> Repetible y testeable
```

**Ejemplo:**
```bash
# Primera llamada
GET /api/excuses/random?seed=999

# Segunda llamada (mismo seed)
GET /api/excuses/random?seed=999

# Respuesta IDÉNTICA (mismo id, mismo texto, mismos fragmentos)
```

## 🚢 Deployment

### Niveles soportados

#### Level Mojarrita ✅
- [x] API funcional + Swagger
- [x] Generador de excusas coherente y reproducible
- [x] Persistencia simple (H2)
- [x] Tests mínimos
- [x] Código limpio + Lombok

#### Level Delfín 🐬
- [ ] Calidad del diseño (en progreso)
- [ ] Patrones (implementado: Repository, Service, DTO)
- [ ] Clean code (implementado: Lombok, separación de concerns)
- [ ] Conventional commits (pendiente)

#### Level Shark 🦈
- [ ] 100% coverage de tests
- [ ] SonarLint sin issues graves
- [ ] PlantUML completo (clase, deploy, componentes, secuencia)

#### Level White Shark ⚪🦈
- [x] Docker desde el inicio
- [ ] Test de integración con RestAssured
- [ ] Arquitectura Hexagonal

#### Megalodon 🏆
- [ ] AI para componer excusas

## 📁 Archivos clave

```
Excusas_Sharks_Challange/
├── pom.xml
├── Dockerfile
├── docker-compose.yml
├── .gitignore
├── README.md (este archivo)
├── src/
│   ├── main/
│   │   ├── java/com/excusas/
│   │   │   ├── model/
│   │   │   ├── dto/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── controller/
│   │   │   └── ExcusasApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql
│   └── test/
│       └── java/com/excusas/service/
│           └── ExcuseServiceTest.java
├── docs/
│   ├── copilot/             # Historial de chat
│   └── uml/                 # Diagramas PlantUML
└── prompts/                 # Archivos de prompts utilizados
```

## 🔗 Integración de datos

Los datos iniciales provienen de archivos JSON en `/docs/json/`:
- `murphy.json` - Leyes de Murphy
- `hofstadter.json` - Axiomas de Hofstadter
- `dilbert.json` - Principios de Dilbert
- `devops_principles.json` - Principios de DevOps
- `dev-memes.json` - Memes de desarrolladores
- `memes_argentinos.json` - Memes argentinos
- etc.

Se importan vía `data.sql`.

## 💡 Convenciones de Commit

Este proyecto sigue **Conventional Commits**:

```bash
git commit -m "feat: agregar endpoint /excuses/ultra"
git commit -m "fix: corregir selección de fragmentos con seed"
git commit -m "test: agregar test de reproducibilidad"
git commit -m "docs: actualizar README con ejemplos"
git commit -m "chore: actualizar dependencias Maven"
```

## 🏷️ Versionado

Versión actual: **0.1.0** (prerelease)

Para crear un tag:
```bash
git tag -a v0.1.0 -m "Release version 0.1.0"
git push origin v0.1.0
```

## 🤝 Contribuyendo

1. Fork el repo
2. Crea una rama: `git checkout -b feature/nueva-funcion`
3. Commit con Conventional Commits
4. Push: `git push origin feature/nueva-funcion`
5. Crea un PR

## 📝 Licencia

Proyecto educativo - Sin licencia específica.

## 👨‍💻 Autor

Desarrollado como ejercicio de evaluación de Copilot.

## 📞 Soporte

Para problemas, revisar:
- Logs en `logs/`
- H2 Console en http://localhost:8080/h2-console
- Swagger UI en http://localhost:8080/swagger-ui.html

---

**¡A generar excusas épicas! 🚀✨**
