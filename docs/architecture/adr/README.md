# Decisiones de arquitectura

Todos los ADR iniciales están propuestos hasta revisión H00.

| ADR | Propuesta | Alternativa y consecuencia | Evidencia antes de aceptar |
|---|---|---|---|
| 001 | Kotlin nativo con Compose | Multiplataforma amplía cobertura pero conserva integración Android. | Matriz Android y viabilidad de UI accesible. |
| 002 | Offline, local, sin cuenta | Backend añade recuperación y sincronización con costo y transferencia de datos. | Flujo esencial completo en modo avión. |
| 003 | Dos módulos iniciales y puertos selectivos | Módulos por feature añaden aislamiento y costo de mantenimiento. | Dependencias acíclicas e independencia de dominio. |
| 004 | Alarmas nativas con degradación | Calendar ofrece interoperabilidad con menor control del estado local. | Spike físico y política Play. |
| 005 | Room y reconciliación persistente | Programar directamente reduce código inicial y dificulta recuperar inconsistencias. | Pruebas de reinicio, callbacks y fallo parcial. |
| 006 | ML Kit integrado y parser conservador | Tesseract añade un comparador local y trabajo de empaquetado. | Benchmark y abstención crítica. |
| 007 | Motor puro determinista | Reglas en UI o IA dificultan reproducibilidad. | Golden cases temporales y propiedades. |
| 008 | Gateway e identidad de servicio solo si se aprueba nube | Llamadas desde APK exponen material de autenticación o control de consumo. | Prueba de límites y contrato de tratamiento. |
| 009 | Spec Kit con Codex y OpenCode | Markdown manual conserva portabilidad con mayor coordinación manual. | Piloto, manifiestos y revisión de hooks. |
| 010 | Orca condicional | Secuencia manual reduce dependencia y preserva el mismo DAG. | Perfiles aprobados y verificación de capacidades. |
| 011 | CI por incremento, release humano | Validación manual ahorra runner y reduce repetibilidad. | Gates y cobertura de permisos según plan. |
| 012 | Minimización y retención acotada | Conservar foto facilita auditoría y amplía exposición. | Prueba de borrado/backup y revisión jurídica. |
