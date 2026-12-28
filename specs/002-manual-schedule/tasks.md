# Tareas · 002 Registro manual y cronograma

| ID | Responsable | Rama propuesta | Depende de | Entrega y evidencia |
|---|---|---|---|---|
| T001 | Producto y Dominio | `docs/manual-schedule-spec` | Foundation | Revisar MS-001–005, ejemplos, alcance y decisiones abiertas. H00 aprueba la spec. |
| T002 | Arquitectura | `feat/manual-schedule-contract` | T001 | Fijar API Kotlin en `android/core/domain/src/main/kotlin/pe/mediplan/domain/schedule/ManualScheduleContract.kt`, junto con errores, invariantes y fixtures aprobados en `contract.md`. Revisión independiente. |
| T003 | Dominio | `feat/manual-schedule-engine` | T002 | Implementar validación y cálculo en el módulo de dominio, con pruebas JVM en `android/core/domain/src/test/kotlin/pe/mediplan/domain/schedule/`. Cubrir MS-002–004 y los casos de frontera aprobados. |
| T004 | Android UI | `feat/manual-schedule-ui` | T002 | Formulario, revisión y vista previa con motor fake en `android/app/src/main/`. Demostrar manejo de bloqueos, modo avión, TalkBack y texto ampliado. Cubrir MS-001, MS-002 y MS-005. |
| T005 | Integración | `feat/manual-schedule-integration` | T003, T004 | Conectar UI con motor real en el punto de composición Android y demostrar los escenarios end-to-end. Retirar el fake de ejecución. |
| T006 | QA y revisión independiente | Rama de integración | T005 | Verificar los escenarios MS-001–005, comprobar Lint, build, pruebas JVM y evidencia de accesibilidad. H00 decide el merge. |

**Paralelismo**. T003 y T004 arrancan desde el mismo SHA del contrato y trabajan en rutas separadas. T004 consume el contrato con un fake, por lo que puede subir su PR sin esperar el motor. Cada PR incluye ID, SHA base, criterios cubiertos y enlace a las pruebas. Actualizar ambas ramas si el contrato cambia. El spike de alarmas conserva su rama propia y su validación física en paralelo con este flujo.
