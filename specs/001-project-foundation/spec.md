# Project Foundation

**Estado:** Foundation aprobada por H00 el 2026-12-07.

## Objetivo

Establecer documentación, límites de seguridad y evidencia de preparación para especificar el incremento manual de MediPlan. El alcance de esta spec es documental y el scaffold de Spec Kit.

## Escenarios

1. H00 puede evaluar alcance y riesgos mediante PRD, SRS, reglas y registro ADR.
2. Arquitectura puede derivar contratos y pruebas de un conjunto explícito de pautas, estados y reglas de privacidad.
3. Un colaborador puede reproducir el inventario y localizar instrucciones, roles, permisos y criterios en Git.
4. El revisor puede recorrer RF, RNF y RN desde `docs/engineering/traceability.md` hasta criterios y riesgos.
5. DevOps puede identificar dónde se almacenaría cada tipo de clave, cómo se limita acceso y qué prueba evita su exposición.

## Aceptación

| Criterio | Evidencia |
|---|---|
| SC-001 · Inventario y herramientas reproducibles | FND-001–003 documentan versiones y restricciones. `specify integration status` indica ambas integraciones y cero errores de manifiesto. La carga en chats nuevos se registra por separado. |
| SC-002 · Decisiones y contratos trazables | FND-005–011 y FND-015 vinculan alcance, reglas, ADR, contratos, corpus y flujos. Cada cuestión pendiente tiene un gate antes de su uso. |
| SC-003 · Cobertura documental de requisitos | FND-013 comprueba que los 58 identificadores del brief tienen un escenario de aceptación o un diferimiento explícito. |
| SC-004 · Custodia de secretos verificable | FND-012 y FND-014 documentan ubicación, mínimo privilegio, responsable, revocación y prueba prevista para las clases de claves. La ejecución del escaneo y del ejercicio de revocación corresponde al bootstrap. |
| SC-005 · Cierre humano | FND-004 y FND-016 registran ratificación y revisión independiente del paquete. El bootstrap Android y la publicación tienen autorizaciones posteriores. |
