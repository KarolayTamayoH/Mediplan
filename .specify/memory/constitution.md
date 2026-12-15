<!--
Sync Impact Report: template → 0.1.0
Added: five core principles, operational constraints and governance.
Ratified by H00 on 2026-12-07. Independent review remains under FND-016.
-->
# Constitución de MediPlan

## Principios

### I. Especificación y trazabilidad

Cada incremento requiere objetivo, requisitos identificados, escenarios observables, plan y aprobación antes de implementar. Cada PR vincula cambios y pruebas a esos requisitos. Las decisiones de arquitectura significativas se registran en ADR.

### II. Seguridad del tratamiento

La app automatiza únicamente pautas explícitas, soportadas y verificadas por la persona usuaria. Una salida OCR sigue siendo un borrador. Cualquier ausencia o ambigüedad en un campo crítico bloquea la activación. El motor aplica reglas deterministas y preserva la diferencia entre alerta, toma y autorregistro. Un profesional revisa los escenarios críticos antes de pruebas con tratamientos reales.

### III. Privacidad y mínimo privilegio

Las funciones esenciales operan offline y sin cuenta. Desarrollo, CI y agentes usan fixtures sintéticos. Secretos, tokens, claves de firma y contenido médico quedan fuera del repositorio, APK, prompts, logs y artefactos. El almacenamiento, retención, backup y borrado verificables se especifican antes de persistir información sensible.

### IV. Límites simples y sustituibles

El dominio se mantiene independiente de Android, almacenamiento, IA y agentes. Las dependencias de plataforma pasan por contratos pequeños, con pruebas compartidas cuando haya varios adaptadores. Los módulos adicionales requieren una responsabilidad y una razón comprobable.

### V. Evidencia y revisión independiente

Las invariantes críticas tienen pruebas reproducibles. Los cambios de app se revisan por una persona o sesión distinta de la autora. La interfaz debe probarse con TalkBack, texto ampliado y errores accesibles. Registrar por separado lo propuesto, probado y aprobado.

## Restricciones operativas

Los agentes solo reciben entradas, rutas y permisos autorizados. El acceso externo, gasto, firma, merge y publicación requieren autorización humana. Los servicios futuros usarán identidades de servicio de alcance mínimo, límites de uso y revocación documentada. El riesgo clínico y legal requiere revisión profesional.

## Flujo de ingeniería

El orden es especificar, aclarar, diseñar, desglosar, revisar y aprobar. El checklist de salida exige trazabilidad, evidencia de la fase y riesgos escalados. El coordinador verifica el estado de cada tarea y escala desviaciones a H00.

## Gobernanza

H00 ratifica esta constitución y aprueba enmiendas y excepciones con motivo, alcance, mitigación y revisión. Un cambio incompatible incrementa la versión mayor, un principio nuevo la menor y una aclaración el parche. Una ratificación establece fecha ISO y adopción explícita. Las revisiones evalúan el diff y el efecto sobre specs y pruebas.

**Versión 0.1.0 · Ratificada por H00 el 2026-12-07**
