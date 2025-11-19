# Plan de refactor a Arquitectura Hexagonal (Ports & Adapters)

Resumen rápido
- Objetivo: migrar de Controller → Service → Repository a una arquitectura hexagonal (domain / application / infrastructure / presentation) de forma incremental y segura.
- Criterios de éxito: build y tests verdes en cada paso, comportamiento público (APIs) sin cambios, cobertura de tests >= la actual, y reporte de PMD/SpotBugs no introducir nuevos P1.

Contrato (mini):
- Inputs: código Java actual en `src/main/java/com/excusas`, tests existentes en `src/test/java`.
- Outputs: nueva estructura de paquetes `domain`, `application`, `infrastructure`, `presentation`; tests adaptados; documentación de migración.
- Error modes: compilación rota (evitar), tests rotos (detener y arreglar), cambios de API accidental (evitar manteniendo controladores/public API hasta el final).

Riesgos y mitigaciones
- Riesgo: romper API pública. Mitigación: mantener controladores existentes como fachada que delegan en nuevos `application` services hasta cortar el viejo código.
- Riesgo: coverage drop. Mitigación: añadir tests antes de mover lógica, mantener pruebas de comportamiento (WebMvcTest/Integration) y unitarias para domain.
- Riesgo: hotspots PMD/SpotBugs. Mitigación: arreglar hallazgos críticos en paralelo y dejar code-style para un PR posterior.

Fases (incrementales)

Fase 0 — Preparación (1-2 horas)
- Crear estructura de paquetes vacía bajo `src/main/java/com/excusas/`:
  - `domain` (entidades, value objects, domain services, ports interfaces)
  - `application` (use-cases, DTOs mapping, application services)
  - `infrastructure` (jpa/adapters, repos impl, external clients)
  - `presentation` (controllers, web adapters)
- Añadir `docs/hexagonal-plan.md` (este archivo).
- Añadir tests smoke si no existen.

Fase 1 — Ports y DTOs (2-4 horas)
- Identificar modelos de dominio: `Fragment`, `Law`, `Meme`, `Role`.
- Crear en `domain/model` simples POJOs (si ya existen modelos, referenciarlos pero empezar a tratar `domain` como fuente de verdad).
- Crear interfaces `domain/ports/out/*RepositoryPort.java` con las operaciones necesarias (findById, save, findAll, findByRoleId, etc.).
- No eliminar implementaciones actuales; los repos actuales pasarán a `infrastructure/jpa` y **implementarán** las interfaces de ports.
- Tests: crear unit tests para ports (mocks) y contract tests si procede.

Fase 2 — Application (2-6 horas)
- Mover la lógica de negocio de `ExcuseService` a `application/usecase/*` (por ejemplo `GenerateExcuseUseCase`, `GetRandomMemeUseCase`).
- Cada UseCase debe depender únicamente de `domain.ports.out.*` (interfaces), no de repos concretes.
- Mantener los DTOs en `application/dto` o `domain/dto` según convenga (prefer `application/dto` para mappers y `domain` para entidades puros).
- Escribir tests unitarios para cada UseCase (mockear ports).

Fase 3 — Infrastructure (2-4 horas)
- Mover repos JPA actuales a `infrastructure/persistence/jpa/*RepositoryImpl` que implementen `domain.ports.out.*`.
- Aislar conversiones Entity <-> Domain inside infrastructure layer.
- Crear adaptadores externos si hay llamadas a servicios externos (none now).
- Tests: pruebas de integración con H2 para repos impl (DataJpaTest) si aplicable.

Fase 4 — Presentation (1-3 horas)
- Crear `presentation/controller/*Controller` que deleguen en `application` usecases.
- Mantener las rutas y contratos actuales (no cambiar firma REST) para evitar romper clientes.
- Reutilizar los WebMvcTests existentes, cambiando mocks para apuntar a `application` instead of old services.

Fase 5 — Cutover y limpieza (1-2 horas)
- Ejecutar pruebas completas y validar cobertura/PMD/SpotBugs.
- Gradualmente eliminar clases antiguas (si existe duplicación) y re-run CI.
- Pequeños refactors: extraer utilidades y limpiar duplicación señalada por SpotBugs/PMD.

Checklist mínimo (por PR incremental)
- [ ] Crear package target vacío y README explicando su propósito.
- [ ] Mover una pieza (ej: `LawService` → `application` + `LawRepository` port + impl) con tests verdes.
- [ ] Ejecutar `mvn -DskipTests=false verify` y adjuntar reportes.
- [ ] Revisar PMD/SpotBugs y cerrar issues P1/P2 si es posible.

Pruebas y validación
- Unit tests: para `domain` (pure logic) y `application` usecases (mock ports).
- Integration tests (DataJpaTest) para `infrastructure` adapters con H2.
- WebMvcTest para `presentation` controllers (mock application usecases).
- Acceptance: ejecutar full `mvn verify` y comparar contract tests (si existen).

Estimación de esfuerzo (tamaño medio de módulo)
- Migración incremental (por entity/service): ~1–3 horas por pieza. Completa: 1–2 días útiles para repo pequeño como este.

Siguientes pasos concretos para empezar (hoy)
1. Crear los paquetes vacíos (ya incluidos en este plan).  
2. Migrar `LawService` como prueba de concepto: crear `domain/ports/out/LawRepositoryPort`, mover lógica mínima a `application/usecase/CreateLawUseCase`, implementar `infrastructure/persistence/jpa/LawRepositoryImpl`.  
3. Ejecutar `mvn -DskipTests=false verify` y validar que tests/coverage/reportes pasen.  

Notas finales
- Mantendré los controladores públicos estables durante la migración para evitar romper consumidores.
- Puedo generar PRs incrementales y parchar el código directamente si quieres que empiece por el ejemplo `LawService` ahora.

---
Generado el: 2025-11-18