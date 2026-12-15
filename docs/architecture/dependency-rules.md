# Dependencias

`app` depende de dominio y compone adaptadores. Dominio usa contratos pequeños propios y depende solo de Kotlin/JVM y del API de tiempo acordado. Android, Room y OCR quedan en adaptadores. Los paquetes de feature intercambian datos mediante casos de uso definidos y evitan dependencias cíclicas. Un checker de arquitectura en CI comprobará que el dominio no importe SDKs de plataforma.

Responsabilidad única para extracción, verificación, planificación y entrega. Inversión de dependencias en límites que cambian o requieren fakes. Sustitución mediante pruebas de contrato; segregación de interfaces mediante operaciones específicas. Incorporar estrategias nuevas cuando haya una variante aprobada.
