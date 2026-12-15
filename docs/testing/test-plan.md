# Plan de pruebas

| Nivel | Escenarios | Evidencia |
|---|---|---|
| Dominio | Límites temporales, intervalos/horas locales, ID estable, cambios de zona, entradas inválidas y estados | Casos y propiedades JVM, 100% de críticos aprobados, objetivo complementario de 90% de ramas críticas |
| Datos | Unicidad, transacciones, migración, caída parcial y borrado | Integración Room y reconciliación con fakes |
| Android | Doze, DND, reboot, force-stop, revocación, horas simultáneas, adelanto y alarma | Matriz emulador/físicos, retrasos y pérdidas con denominador y exclusiones |
| UX | Manual y OCR, flechas de error, TalkBack, texto ampliado, contraste y offline | Flujos instrumentados y revisión manual |
| Privacidad | Logs, backup, traslado, temporales, lockscreen, borrado e invalidación de clave | Marcadores sintéticos, checklist y evidencias saneadas |
| Secretos | Marcador que bloquea escáner, PR de fork sin secretos, AAB sin claves y simulación de revocación | Registros saneados y aprobación de Seguridad |

- RN-012. Dada una toma vencida sin registro, cuando se abre su detalle, entonces se mantiene el cronograma futuro y se muestra el acceso a instrucciones verificadas o consulta profesional. Verificar que la UI no sugiera cambios ni dosis de compensación.
- RN-009/RNF-015. Dados dos intentos concurrentes de confirmar la misma toma y callbacks duplicados, cuando se procesan o reintentan, entonces se aplica una sola transición por acción y no se duplican tomas ni alertas. Una corrección explícita posterior conserva su propio evento auditable.
