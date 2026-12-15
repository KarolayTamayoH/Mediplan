# Instrucciones de MediPlan

Lee `.specify/memory/constitution.md`, la spec y el encargo activo. Consulta los roles en `docs/engineering/roles.md`. Reporta ID, commit base, diff, comandos, pruebas y bloqueos.

Foundation está aprobada. El bootstrap Android tiene alcance de infraestructura de build y CI. Cada función requiere spec y aprobación propias. H00 decide ratificación, merges, gasto y publicación. Trabaja en rutas asignadas con mínimo privilegio. Usa fixtures sintéticos. Mantén las claves, credenciales privadas, datos médicos y material de firma fuera de archivos, prompts, logs, artefactos y Git.

Verifica los manifiestos con `specify integration status` y el diff con `git diff --check`. El entorno y los comandos de build están en `docs/engineering/android-bootstrap.md`.
