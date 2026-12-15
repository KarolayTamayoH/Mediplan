# Inventario de Foundation

Base `981b75e` en `docs/foundation-planning`, worktree `foundation-planning`. `main` tiene otro worktree. La referencia local `origin/main` coincide con el commit base. Plan, visibilidad y controles remotos están pendientes. Los archivos originales son `MEDIPLAN_MASTER_BRIEF.md`, `CODEX_KICKOFF.md` y `.gitignore`.

| Comprobación | Resultado |
|---|---|
| macOS y editor | macOS 15.7.4 arm64, VS Code 1.147.0 arm64 |
| Git y agentes | Git 2.50.0, Codex 0.174.0, OpenCode 1.19.3, Gemini 0.72.0 |
| Orca | 1.4.237. El sandbox rechazó la conexión local con `runtime_access_denied`. La consulta de estado autorizada confirmó Orca en ejecución. Autenticación, cuotas y perfiles efectivos de workers pendientes. |
| Spec Kit | 1.4.9.dev0. Piloto con `specify init --here --integration codex --non-interactive` y `specify integration install opencode --integration-options="--events false"`. Estado OK, Codex por defecto, ambas integraciones registradas. Los artefactos generados se incorporaron al worktree sin ejecutar inicialización Git allí. |
| Android | JDK 24.0.1 arm64. Gradle, adb y sdkmanager ausentes de PATH. Android Studio y SDK ausentes en rutas habituales. Sin Android env ni wrapper. Elegir AGP/Gradle/JDK y SDK tras Foundation. |

Convención propuesta: rama por incremento, commit base explícito, un PR coherente por unidad revisable y H00 como autoridad de merge. La validación actual cubre generación y manifiestos, con descubrimiento en un nuevo chat de cada CLI pendiente.
