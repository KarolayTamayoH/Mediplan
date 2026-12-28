# Plan de entregas en paralelo

Foundation y el bootstrap ya se integraron en el [PR #1](https://github.com/KarolayTamayoH/Mediplan/pull/1). Pasaron el build Android, Android Lint, la validación del wrapper y Gitleaks en [GitHub Actions](https://github.com/KarolayTamayoH/Mediplan/actions/runs/49641216438).

## Ola actual

| Entrega | Worker | Base y rama propia | Rutas de escritura | Criterio para subir | Dependencia |
|---|---|---|---|---|---|
| ALM-001 · Spike Android | Android | `origin/main` → `spike/android-alarms` | `android/alarm-spike/` y alta optativa en `android/settings.gradle.kts` | APK de prueba compilado, comandos ADB reproducibles y app principal fuera del módulo experimental | Bootstrap integrado |
| QA-001 · Ejecución y resultados | QA | `spike/android-alarms` en el SHA publicado por Android → `qa/alarm-spike-results` | `docs/testing/alarm-spike-results.md` | Resultados por escenario, permisos, retrasos y casos pendientes | Puede preparar el guion desde ahora. La medición espera el APK de ALM-001. |
| SPEC-002 · Registro manual y cronograma | Producto + Dominio | `origin/main` → `docs/manual-schedule-spec` | `specs/002-manual-schedule/` | Alcance, casos de aceptación, reglas abiertas y trazabilidad. Dejar la política de entrega pendiente del spike. | Puede empezar en paralelo con ALM-001 y la preparación de QA-001. |

Comenzar con dos workers concurrentes. Android y Producto + Dominio pueden avanzar juntos. Cuando Android publique su avance, QA toma la plaza y fija el SHA del APK. Preparar el guion de QA mientras se habilita la conexión USB del teléfono. La revisión de ALM-001 corresponde a una sesión distinta a la autora. El coordinador comparte cambios de base, bloqueos y estado de cada PR.

## Entrega por worker

1. Crear un worktree y una rama por entrega desde la base indicada. Registrar el SHA de partida, rutas y aceptación.
2. Hacer commit y push a la rama asignada una vez pasen las verificaciones de la entrega. Reportar SHA remoto, pruebas y riesgos. Con acceso GitHub autorizado para esa sesión, abrir su PR. QA puede abrir un PR contra `spike/android-alarms` mientras el spike está en revisión y cambiar la base a `main` tras integrarlo.
3. Revisar diff y CI con otra persona o sesión. H00 autoriza merge. Si una sesión carece de permiso de push, entrega el commit y el coordinador gestiona la publicación con el acceso aprobado.
4. Incorporar los resultados de QA a SPEC-002 antes de aprobar la política de recordatorios. Las tareas de producto que dependan de esa política esperan esa revisión.

## Instalaciones

Antes de cualquier instalación, el coordinador indica herramienta y versión cuando se conozca, tarea que habilita, beneficio para MediPlan, destino y costo. Si requiere almacenamiento considerable o aceptación de términos, lo informa y obtiene la autorización correspondiente antes de ejecutar. Los workers informan herramientas faltantes al coordinador.

Para ALM-001 y QA-001 se prepararon Temurin 17 para compilar el APK, el SDK y Build Tools 36 para construirlo, y Android Platform-Tools (ADB) para instalar el APK y medir las alarmas en el teléfono por USB. El JDK y el SDK están en carpetas temporales fuera del repositorio.
