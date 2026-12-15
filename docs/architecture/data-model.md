# Modelo de datos y estados

| Entidad | Identidad y responsabilidades |
|---|---|
| Receta | ID, referencia temporal opcional y procedencia; 0..N tratamientos. |
| Tratamiento | ID, estado, receta opcional y revisión activa. |
| Pauta versionada | Medicamento, presentación, dosis/unidad/vía, frecuencia, zona, inicio y límite verificados. Una revisión puede contener varias pautas. |
| Toma | Identidad única por pauta versionada y posición estable, instante previsto, estado y hora registrada. |
| Recordatorio | Clave única por toma y tipo, instante, estado deseado y reconciliación. |
| Registro | Acción, instante, estado anterior/nuevo y origen de corrección. |

Tratamiento: borrador → verificado → activo → completado o finalizado. Toma: programada → pendiente → tomada, omitida, no registrada o cancelada según contexto. Una corrección conserva el evento anterior. Vigencia de alertas y estado de toma son independientes. Las ediciones preservan trazabilidad histórica y cancelan efectos pendientes. Definir FKs, transacciones, índices, retención y migración en la spec técnica posterior.
