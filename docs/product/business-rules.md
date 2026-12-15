# Reglas e invariantes

| Pauta | Conducta propuesta |
|---|---|
| Intervalo explícito `cada N horas` | Calcular por tiempo transcurrido desde un inicio confirmado. Verificar fecha final o cantidad de tomas explícita. |
| Horas explícitas del día | Interpretar como horas locales del plan. Confirmar zona y vista previa. |
| Frecuencia diaria sin horarios | Permitir asignación solo si mantiene instrucciones explícitas y la persona puede verificar la interpretación. La regla exacta queda sujeta a revisión clínica. |
| Relación con comidas o rutinas | Automatizar solo si se puede representar fielmente y confirmar. |
| Condicional, ilegible, variable o escalonada | Bloquear automatización y solicitar aclaración profesional. |

Confirmar medicamento, cantidad, unidad, vía, frecuencia, inicio y fin, además de presentación o concentración cuando proceda. Aplicar los mismos controles a OCR y alta manual. Los estados del plan, toma y alarma son independientes. Ausencia de respuesta queda como no registrada. Posponer solo afecta la alerta. Edición versiona la pauta y cancela futuras alarmas obsoletas. Las correcciones preservan la historia de acciones salvo borrado explícito.

Pendiente de aprobación clínica: gramática exacta, interpretación de duración, inclusividad de límites, zonas y viajes, horas repetidas o inexistentes, inicio pasado y registros tardíos. La spec del motor requiere ejemplos deterministas para cada caso aceptado.

Ante una toma olvidada o vencida, mostrar el estado de registro y remitir a las instrucciones verificadas o a un profesional. La app no sugiere compensar, duplicar ni reorganizar dosis. El cronograma futuro permanece según la pauta aprobada (RN-012).
