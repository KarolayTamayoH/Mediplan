# 002 · Registro manual y vista previa del cronograma

**Rama propuesta** `docs/manual-schedule-spec`

**Estado** Borrador técnico para revisión y aprobación H00.

**Alcance** Primer flujo interactivo verificable de MediPlan con datos sintéticos.

## Escenarios de usuario y aceptación

### US1 · Introducir y verificar una pauta (P1)

La persona usuaria transcribe una pauta explícita y revisa sus datos antes de obtener una vista previa. El flujo funciona en modo avión y sin cuenta.

1. Dado un borrador completo de «Medicamento ficticio A», cuando se solicita revisar, entonces aparecen medicamento, cantidad, unidad, vía, pauta, inicio, límite y zona. Se muestra presentación o concentración cuando corresponda.
2. Dado un campo crítico ausente o una instrucción ambigua, cuando se intenta verificar, entonces se conserva el borrador en la sesión y se explica el bloqueo junto al campo. Para una instrucción ambigua se remite a aclaración profesional.
3. Dado un borrador verificado, cuando se edita un campo crítico, entonces se invalida la verificación y la vista previa anterior hasta que se revisen los campos de nuevo.
4. Dado un error, cuando se usa TalkBack o texto ampliado, entonces el mensaje se puede percibir, asociar a su campo y corregir sin perder el resto del borrador.

### US2 · Consultar una vista previa verificable (P1)

La persona usuaria puede contrastar los horarios calculados con su pauta. El flujo se prueba de forma independiente con una entrada verificada sintética.

1. Dado un inicio `2026-12-29 08:00 America/Lima`, repeticiones explícitas cada ocho horas y tres tomas totales, entonces la vista previa muestra `08:00`, `16:00` y `00:00` del día siguiente, con fecha y zona visibles.
2. Dadas las mismas entradas verificadas repetidas, entonces se obtienen las mismas ocurrencias ordenadas y sin duplicados.
3. Dadas horas explícitas `08:00` y `20:00`, inicio `2026-12-29 08:00 America/Lima` y dos tomas totales, entonces la vista previa conserva esas horas locales y el orden cronológico.
4. Dada una instrucción como «según necesidad», «dos veces al día» sin horarios explícitos o una hora local con dos instantes posibles, entonces se muestra por qué queda fuera del alcance y la persona permanece en el borrador.
5. Dado un cronograma mostrado, cuando el sistema cambia de zona, entonces el resultado sigue asociado a la zona confirmada y la UI conserva esa referencia visible.

## Requisitos

| ID | Resultado exigido | Trazabilidad Foundation |
|---|---|---|
| MS-001 | Alta manual de los campos confirmables y funcionamiento offline. | RF-006, RF-007, RNF-001 |
| MS-002 | Verificación explícita, errores por campo e invalidación al editar. | RF-006, RNF-016, RN-001 |
| MS-003 | Vista previa determinista, ordenada, con hora, fecha y zona. | RF-008, RN-008, RN-010, RN-014 |
| MS-004 | Abstención ante instrucción ambigua, condicional o fuera de las variantes definidas. | RN-002, RN-011, RN-013 |
| MS-005 | Interfaz accesible y datos de sesión fuera de logs y telemetría. | RNF-005, RNF-010 |

## Criterios de cierre

- Los escenarios de US1 y US2 pasan con fixtures sintéticos y el flujo inicio → borrador → verificación → vista previa se demuestra en modo avión.
- El motor devuelve un resultado idéntico al repetir las entradas, y evita una vista previa ante cada caso bloqueante enumerado.
- Una revisión independiente inspecciona el contrato, los resultados de las pruebas JVM y la demo Android. La revisión con tratamientos reales exige aprobación clínica previa.

## Decisiones y límites

Esta entrega termina en una vista previa en memoria. Activación, persistencia clínica, notificaciones, OCR e historial pertenecen a incrementos posteriores. Se propone un conjunto mínimo con intervalo explícito o lista de horas explícitas y cantidad total explícita de tomas. La cantidad total incluye la primera toma y admite de 1 a 100 tomas. La vista previa bloquea un inicio anterior a la referencia capturada para la revisión. El informe de Doze informa la futura política de alertas. Quedan por resolver en sus propias specs el fin por duración o fecha, la persistencia y eliminación, y el comportamiento de un plan activo al viajar.
