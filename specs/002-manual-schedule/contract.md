# Contrato propuesto · Motores y UI de 002

La UI envía un borrador completo y un snapshot de referencia temporal explícito. El dominio responde con un resultado exhaustivo y sin efectos laterales. Los nombres Kotlin se ratifican con el PR de contrato.

| Elemento | Forma propuesta |
|---|---|
| Borrador | Campos textuales de medicamento, unidad, vía y presentación o concentración cuando corresponda, cantidad decimal de dosis, inicio local, identificador de zona, pauta tipada y límite de tomas |
| Pauta | Intervalo de horas entero positivo desde el primer instante, o lista no vacía de horas locales explícitas que incluye la hora de inicio |
| Límite | Cantidad total positiva y explícita de tomas, incluida la primera |
| Verificación | Confirmación explícita de los campos en su versión actual. El dominio valida de nuevo los datos. Una edición descarta la confirmación. |
| Éxito | Lista inmutable y cronológica de instantes y representaciones locales derivadas en la zona confirmada |
| Bloqueo | Campo y motivo tipado, incluidos campo ausente o inválido, instrucción sin soporte, hora inexistente o ambigua y límite excedido |

El mismo borrador confirmado y la misma referencia producen el mismo resultado. El motor calcula intervalos a partir de instantes y horarios explícitos a partir de calendario local. Las horas locales ambiguas o inexistentes se bloquean antes de emitir una vista previa. Los duplicados de una lista de horas se rechazan y se indica que la persona debe verificar la pauta. El motor no infiere horarios, dosis, zonas ni límites.

## Límites del primer incremento

El total permitido es de 1 a 100 tomas, incluida la primera. El inicio se compara con el instante explícito capturado al comenzar la revisión y se acepta si coincide con esa referencia o es posterior. Esa referencia se conserva para la vista previa de la misma revisión. Una edición invalida la confirmación. Los horarios repetidos de la lista se rechazan incluso si el límite se alcanzaría antes de utilizarlos. Los horarios civiles ambiguos o inexistentes bloquean toda la vista previa cuando hagan parte del resultado solicitado. Los intervalos se calculan por tiempo transcurrido desde un inicio inequívoco.

El contrato Kotlin vive en `android/core/domain/src/main/kotlin/pe/mediplan/domain/schedule/ManualScheduleContract.kt`. La UI debe reportar errores de formato al convertir su entrada antes de entregar tipos al motor. El dominio verifica de nuevo sus entradas tipadas. La implementación se limita a la vista previa en memoria y se valida con datos ficticios.

La lista de horas se copia al construir la pauta para preservar la confirmación. El formulario acepta precisión de minutos y orienta a elegir el próximo minuto o uno posterior. El dominio conserva la comparación exacta por instante. Antes de usar tratamientos reales, definir cómo la persona declara si presentación o concentración aplica y bloquear la omisión cuando sea obligatoria.
