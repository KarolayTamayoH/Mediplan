# Modelo de amenazas

Flujo local: cámara o selector → archivo de trabajo interno → OCR y revisión → plan validado en Room → alarma con referencia mínima → autorregistro. Límites: Android y sus backups, almacenamiento del dispositivo, pantalla bloqueada y toolchain. El flujo de desarrollo usa fixtures sintéticos y mantiene separados el workspace y proveedores de agentes.

| Amenaza | Control | Verificación |
|---|---|---|
| Clave filtrada desde APK, Git o CI | Sin secretos en cliente, configuración versionada, BuildConfig, prompts, logs ni artefactos. Validar PR e historial con escaneo de secretos. | QA usa marcadores sintéticos y verifica bloqueo de PR, inspección de AAB y ausencia en logs. |
| Credencial de CI comprometida | PR con permisos mínimos. Los workflows de código no confiable operan sin secretos. Producción usa identidad de corta duración donde haya soporte. Firma y Play bajo entorno restringido y aprobación H00. | DevOps revisa permisos de `GITHUB_TOKEN`, scopes, entorno, dependencias fijadas y prueba un PR de fork. |
| Uso indebido por agente | Roles y red mínimos, sin acceso a gestores de secretos, credenciales de release, archivos de usuario ni datos médicos. Revisar flags de bypass antes de lanzar. | A08 valida permisos efectivos del perfil y evidencia de accesos restringidos. |
| Pérdida de dispositivo, backup o transferencia | Almacenamiento interno, exclusión explícita de datos médicos en backup y traslado, notificaciones genéricas. Cifrado según amenaza y claves gestionadas por Android Keystore. | Inspección de backups, reinstalación y restauración, pantalla bloqueada, invalidación de clave y borrado con datos sintéticos. |
| Entrada OCR maliciosa o errónea | Tratar texto como dato, validar esquema, limitar tamaño, preservar evidencia y bloquear campos críticos ambiguos. | Fixtures sintéticos de texto imperativo, dosis cruzadas, entradas grandes y ausencias críticas. |
| Proveedor futuro comprometido o abuso | Credenciales por ambiente y proveedor, identidad de servicio, gestor de secretos, cuotas y límite de uso en gateway. | Revisión contractual, simulación de revocación, rechazo por encima de límites y prueba de desconexión. |

## Gestión de secretos y claves

- **Claves locales Android.** Generarlas mediante Keystore cuando el diseño de cifrado se apruebe. Registrar propósito, alias y versión sin valores sensibles. Diseñar migraciones y manejo de claves invalidadas. Usar APIs y criptografía mantenidas. Las claves deben seguir separadas de los datos y de los backups.
- **Firma y distribución.** H00 custodia material de firma y recuperación. Separar claves de upload y app signing cuando aplique Play App Signing. Preferir una identidad de release de corto alcance. Si se requiere una clave persistente, guardarla en un gestor aprobado y documentar custodio, propósito, vigencia y procedimiento de recuperación.
- **Credenciales futuras de proveedores.** Preferir identidad de workload. Si un proveedor requiere una API key, mantenerla del lado servidor en un gestor aprobado, con alcance y ambientes separados. Rotar y revocar con responsable asignado, sustitución validada y fecha de caducidad documentada. Los equipos locales usan identificadores de configuración o valores ficticios.
- **Exposición.** Detener el flujo afectado, revocar o rotar la credencial, informar a H00 y Seguridad, preservar evidencia sin copiar el valor, determinar alcance y revisar obligaciones de notificación. La limpieza de archivos, artefactos o historial se evalúa después de invalidar la credencial y previa autorización. Revalidar scopes y gates antes de reanudar.
