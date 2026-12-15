# Matriz de trazabilidad Foundation

Los vínculos apuntan a escenarios planificados. La evidencia de ejecución se incorpora después del bootstrap.

| Escenario | Requisitos | Aceptación y evidencia prevista |
|---|---|---|
| OCR | RF-001, RF-002, RF-003, RF-004, RF-005, RF-019, RNF-003, RNF-014, RN-002, RN-016 | Una receta sintética degradada produce evidencia, faltantes o abstención. Recaptura y entrada manual offline. Benchmark por campo y contrato de sustitución. |
| VER | RF-006, RF-007, RNF-016, RN-001, RN-010, RN-011, RN-013, RN-014 | Una pauta crítica ambigua permanece bloqueada. Una pauta explícita y confirmada permite vista previa fiel. Suites de dominio y UX. |
| MOT | RF-008, RNF-006, RNF-007, RNF-015, RN-003, RN-008, RN-009 | Repetir generación con iguales entradas conserva IDs y resultados. Límite temporal y reglas explícitas. Confirmaciones concurrentes o callbacks duplicados no duplican transiciones, tomas ni alertas. Pruebas JVM, propiedades y checker de arquitectura. |
| ALT | RF-009, RF-010, RF-014, RF-015, RF-017, RNF-008, RNF-012, RNF-017, RN-015 | Reboot y cambio de permiso conservan solo alertas vigentes. Probar puntualidad por dispositivo y choque de preaviso y alarma. Personalización fuera de P0. |
| HIS | RF-011, RF-012, RF-013, RF-018, RN-004, RN-005, RN-006, RN-007, RN-012 | Silenciar o posponer conserva el estado de toma. Corrección auditable, finalización cancela futuras alertas. Ante una toma olvidada, mostrar instrucciones verificadas o consulta profesional y preservar el cronograma. Estadísticas locales fuera de P0. |
| PRI | RF-016, RNF-004, RNF-005, RNF-019, RNF-020 | Marcadores sintéticos quedan fuera de logs, backups, pantalla bloqueada y artefactos. Borrado revierte efectos. Escaneo bloquea token simulado. |
| UX | RNF-001, RNF-002, RNF-010, RNF-011 | Recorrido manual y OCR en modo avión, arranque medido, TalkBack, escalado y strings localizados. |
| OPS | RNF-009, RNF-013, RNF-018 | MVP local, consumo de CI registrado, ningún costo cloud en V1. Handoff reproducible al sustituir agente. |
| P2 | RF-020, RF-021, RF-022 | Diferido. Requiere spec, contrato de privacidad, revocación, deduplicación y aprobación humana. |
