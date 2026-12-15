# Diseño del sistema

Propuesta: monolito modular Android en Kotlin/Compose, offline, en español y sin cuenta. Comenzar con `android/app` y `android/core/domain`. App compone UI con ViewModel/UDF y adaptadores. Room persiste planes, tomas y estado deseado de alertas. ML Kit y parser entregan un borrador. El motor puro deriva tomas desde un plan confirmado. AlarmManager ejecuta alertas y una reconciliación persistente corrige fallos parciales. WorkManager sirve para trabajo diferible.

La programación de Android no es atómica con Room. La transacción persiste versión, estado deseado e identificadores. Luego se reconcilian cancelaciones y altas mediante IDs estables. Un callback comprueba si su toma y versión siguen vigentes antes de cambiar estado. Ante fallo queda trabajo recuperable y el diagnóstico refleja degradación.

Hilt queda para cuando el ensamblaje explícito lo justifique. Evitar módulos por pantalla. Un futuro gateway se incorpora como adaptador externo después de aprobar privacidad, contrato, costo e identidad. Consultar el registro ADR y los contratos.
