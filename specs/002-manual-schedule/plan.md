# Plan de implementación · 002

**Estado** Borrador. La aprobación H00 y el contrato estable preceden a la implementación.

## Diseño

Usar el monolito Android existente. El formulario, la revisión y la vista previa viven en el módulo Android con flujo unidireccional de estado. El motor vive en `android/core/domain` y se prueba en la JVM, separado de Android, almacenamiento y alarmas. Funcionamiento offline con estado en memoria para esta entrega.

| Frente | Rutas propuestas | Verificación |
|---|---|---|
| Contrato común | `android/core/domain/src/main/kotlin/pe/mediplan/domain/schedule/ManualScheduleContract.kt` | Firma, variantes de entrada, errores y fixtures canónicos aprobados. |
| Motor | `android/core/domain/src/main/kotlin/pe/mediplan/domain/schedule/` y pruebas equivalentes en `src/test/kotlin/` | Casos sintéticos de validación, orden, DST, repetición y límites. |
| UI | `android/app/src/main/` | Prueba con fake, modo avión, TalkBack y escalado de texto. El worker UI es propietario de sus ajustes de Gradle y manifiesto. |
| Integración | Composición en `android/app/src/main/` | Demo end-to-end con motor real. Solo el integrador cambia el punto de composición después de la entrega UI. |

Cualquier dependencia nueva se identifica con propósito y costo antes de incorporarse. La elección de Compose sigue el diseño de Foundation. El PR UI debe fijar cualquier dependencia incorporada y pasar build y Lint.

## Verificación de constitución

- **I:** requisitos MS-001–005 y escenarios de aceptación enlazados a tareas.
- **II:** la verificación caduca con la edición. Los casos ambiguos se bloquean y el ensayo usa datos sintéticos.
- **III:** estado en memoria, flujo sin red y ausencia de entradas de usuario en logs.
- **IV:** contrato pequeño y motor Kotlin puro.
- **V:** pruebas JVM, demo Android accesible y revisión independiente antes de integrar.

Revalidar estos criterios tras cerrar los valores abiertos del [contrato](contract.md).
