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

**Antes de congelar el contrato**, H00 debe ratificar las variantes de pauta, la semántica del límite y un máximo de ocurrencias para acotar recursos. Definir también el tratamiento del inicio pasado. Hasta ratificarlo, el fixture de inicio pasado se mantiene como caso bloqueante propuesto. Las personas responsables de motor y UI consumen el mismo contrato aprobado y prueban mediante fixtures sintéticos.
