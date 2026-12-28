# Resultados del spike de alarmas

## Ensayo de control en teléfono físico

15 de diciembre de 2026, hora de Lima. Redmi Note 14 Pro conectado por USB. Se programaron avisos ficticios mediante `AlarmManager.setExactAndAllowWhileIdle`, con una separación de diez minutos.

| Aviso | Hora programada | Recepción en la app | Observación |
|---|---|---|---|
| Preaviso | 16:22:04.795 | 16:22:04.822 (+27 ms) | La persona usuaria confirmó que vio la notificación y oyó el sonido. |
| Alarma principal | 16:32:04.795 | 16:32:04.838 (+43 ms) | La persona usuaria confirmó que apareció la notificación. |

Las marcas de tiempo provienen del estado de la app de prueba. Es la primera repetición de control. Las secciones siguientes registran los ensayos disponibles de permisos y Doze. Quedan pendientes más repeticiones y el reinicio.

## Permiso de alarmas exactas

Al cambiar temporalmente el AppOp de la app de prueba de `allow` a `deny` por ADB, el Redmi registró ambos avisos como programados. El resultado es inconcluso para una denegación desde la UI de HyperOS. El permiso original `allow` se restauró y se verificó. Se detuvo la app de prueba para cancelar los avisos de ese intento. Repetir desde el acceso especial de la app en Ajustes.

Al desactivar **Permitir alarmas y recordatorios** en Ajustes de HyperOS, la app registró `start_exact_denied` para preaviso y alarma principal. Ninguno se programó. La consulta de AppOps por ADB aún mostraba `allow`, por lo que el resultado se verificó mediante la respuesta de la app a la API de Android. El permiso quedó desactivado tras el ensayo.

## Doze profundo en el Redmi

15 de diciembre de 2026, hora de Lima. Una repetición con USB conectado y Doze profundo forzado. Se confirmó el estado `IDLE` antes del preaviso. El seguimiento consultó únicamente el estado de los avisos ficticios de la app.

| Aviso | Hora programada | Recepción observada |
|---|---|---|
| Preaviso | 16:55:52.659 | 16:55:52.678 (+19 ms) |
| Alarma principal | 17:05:52.659 | Sin marca de recepción en la ventana observada, que incluyó al menos 60 segundos posteriores a la hora prevista. |

El Redmi reportó `ACTIVE` al finalizar y la comprobación de Doze forzado devolvió `false`. La consulta posterior de la app quedó bloqueada por la desaparición del ADB temporal. Sigue abierta la posibilidad de una entrega posterior. Una sola repetición tampoco aísla la causa del retraso.

Próxima comparación técnica: mantener la misma hora objetivo de la alarma principal y programar únicamente esa alerta. Comparar el resultado con el par preaviso + principal en el mismo dispositivo antes de adoptar la política de recordatorios.
