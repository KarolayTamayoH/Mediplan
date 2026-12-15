# Registro de riesgos

| ID | Riesgo | Responsable | Gate propuesto |
|---|---|---|---|
| R01 | Error en dosis o frecuencia | Dominio y asesor clínico | Cero activaciones no verificadas. Matriz de campos críticos y escenarios revisados. |
| R02 | Alarmas perdidas o duplicadas | Android y QA | Spike físico, métricas de entrega y degradación visible. |
| R03 | Exposición de datos médicos | Seguridad | Prueba de logs, backups, pantalla bloqueada y borrado sintético. |
| R04 | Exposición de secretos o firma | Seguridad y DevOps | Escaneo bloqueante, separación de firma y ejercicio de revocación. |
| R05 | Rechazo en Play o clasificación incierta | H00 | Análisis clínico/legal y checklist de plataforma antes de beta. |
| R06 | Exceso de permisos o gasto | A00 y H00 | Preflight de perfiles, uso dentro de cuota y presupuestos de US$0 en Foundation. |
| R07 | Alcance o arquitectura excesivos | Arquitectura | ADR y evaluación del primer incremento manual. |
