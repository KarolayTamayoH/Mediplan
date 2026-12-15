# Evidencia para revisión de Foundation

Estado: constitución ratificada por H00 el 2026-12-07. FND-016 cerrado con aprobación final de H00 el 2026-12-07, tras la revisión independiente y la incorporación de sus hallazgos.

- Base Git: 981b75e, rama docs/foundation-planning. El diff de los documentos originales y .gitignore está vacío. Los nuevos archivos están sin stage.
- Spec Kit 1.4.9.dev0: status OK; Codex por defecto y OpenCode adicional. Cero archivos gestionados modificados o faltantes y cero rutas de manifiesto inválidas. El descubrimiento en sesiones nuevas queda pendiente.
- La matriz cubre los 58 IDs RF, RNF y RN del brief. La presencia de un ID confirma trazabilidad documental. La aceptación funcional exige ejecutar las pruebas después del bootstrap.
- Los controles de secretos y claves están en la constitución, el modelo de amenazas, el plan de pruebas y los gates de CI y release. El escáner bloqueante se implementa con CI posterior.
- La delegación queda pendiente de perfiles efectivos, autenticación y cuotas verificadas. La preparación documental se ejecutó secuencialmente.
- H00 ratificó la constitución v0.1.0. La revisión del paquete incluye alcance y ADR. Una sesión independiente revisó el paquete y sus hallazgos quedaron registrados abajo. El siguiente gate requiere autorización separada antes de instalar o producir cambios Android.

## Comprobación de coherencia

Se resolvieron dos hallazgos del cruce entre spec, plan y tareas: la dependencia de los contratos respecto al modelo de amenazas estaba implícita en el plan y la aceptación de Foundation faltaba vincularla con evidencia por tarea. La comprobación fue realizada por la sesión autora.

## Revisión independiente A10

Un agente Codex separado revisó en solo lectura la base 981b75e. Confirmó integridad de los manifiestos, cobertura de 58 IDs y presencia de controles de claves y secretos. Reportó una deficiencia alta de aceptación de RN-012 y dos medias sobre idempotencia de confirmaciones y comparativa de alternativas. La sesión coordinadora incorporó los casos de aceptación y una comparativa por categorías. La validación Android, las decisiones clínicas y legales y la prueba de los controles de firma tienen sus propios gates posteriores.
