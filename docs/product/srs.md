# Especificación de requisitos

Los requisitos se derivan del brief. Los criterios siguen como propuestas hasta FND-016.

| ID | Requisito | Prioridad | Aceptación inicial |
|---|---|---|---|
| RF-001 | Captura por cámara | P0 | Captura y cancelación sin pérdida de estado. |
| RF-002 | Importar fotografía | P0 | Usar selector de sistema, sin acceso amplio innecesario. |
| RF-003 | Calidad de imagen | P0 | Advertir imagen deficiente y permitir recaptura. |
| RF-004 | OCR local | P0 | Obtener texto offline con modelo integrado. |
| RF-005 | Extracción estructurada | P0 | Campos con fuente/estado; desconocidos permanecen nulos. |
| RF-006 | Validación manual | P0 | Imposible activar una pauta no confirmada. |
| RF-007 | Registro manual | P0 | Crear borrador sin cámara ni internet. |
| RF-008 | Generar cronograma | P0 | Vista previa determinista de pautas soportadas, sin duplicados. |
| RF-009 | Preaviso | P0 | Una notificación por toma, 10 minutos antes por defecto; evitar preavisos retroactivos. |
| RF-010 | Alarma principal | P0 | Sonido autorizado a la hora en condiciones compatibles; degradación explícita. |
| RF-011 | Acciones de alerta | P0 | Confirmar, omitir, silenciar y posponer con semántica independiente. |
| RF-012 | Historial | P0 | Mostrar horas planificadas y registradas con estados diferenciados. |
| RF-013 | Modificar/finalizar | P0 | Cancelar/reconciliar alertas futuras; preservar historial salvo borrado explícito. |
| RF-014 | Recuperación tras reinicio | P0 | Reprogramación idempotente; alertas vencidas no simulan toma. |
| RF-015 | Diagnóstico | P0 | Mostrar permisos, restricciones detectables y ofrecer alarma de prueba. |
| RF-016 | Borrado | P0 | Eliminar datos vinculados, archivos temporales y alarmas. |
| RF-017 | Personalización | P1 | Ajustar sonido, vibración y anticipación dentro de capacidades del OS. |
| RF-018 | Estadísticas | P1 | Mostrar proporción autorregistrada, no adherencia clínica verificada. |
| RF-019 | Extracción multimodal | P1 | Evaluación sintética inicialmente; producción cloud requiere gate separado. |
| RF-020 | Google Calendar | P2 | Exportación opcional, consentimiento y deduplicación. |
| RF-021 | Sincronización | P2 | Contratos, conflictos, autenticación y borrado definidos antes de habilitar. |
| RF-022 | Cuidadores | P2 | Permisos delegados, revocación y control del titular. |
| RNF-001 | Funciones esenciales offline; sin cuenta ni conectividad requerida. | Calidad | Funciones esenciales offline; sin cuenta ni conectividad requerida. |
| RNF-002 | Inicio usable <2 s en dispositivo de referencia, métrica a especificar. | Calidad | Inicio usable <2 s en dispositivo de referencia, métrica a especificar. |
| RNF-003 | OCR local <5 s para imágenes representativas, percentil y hardware a definir. | Calidad | OCR local <5 s para imágenes representativas, percentil y hardware a definir. |
| RNF-004 | Ninguna credencial privada dentro del APK, repo o logs. | Calidad | Ninguna credencial privada dentro del APK, repo o logs. |
| RNF-005 | Ningún dato médico en logs, analytics, crash reports ni prompts de agentes. | Calidad | Ningún dato médico en logs, analytics, crash reports ni prompts de agentes. |
| RNF-006 | Dependencias acíclicas y dominio sin Android, Room ni proveedores IA. | Calidad | Dependencias acíclicas y dominio sin Android, Room ni proveedores IA. |
| RNF-007 | Cobertura de ramas del dominio crítico objetivo ≥90%; 100% escenarios críticos aprobados. | Calidad | Cobertura de ramas del dominio crítico objetivo ≥90%; 100% escenarios críticos aprobados. |
| RNF-008 | ≥99% alertas dentro de ±60 s en matriz controlada compatible; contabilizar fallos y condiciones excluidas. | Calidad | ≥99% alertas dentro de ±60 s en matriz controlada compatible; contabilizar fallos y condiciones excluidas. |
| RNF-009 | Costos de cálculo local independientes del total de usuarios; gateway futuro escalable con límites. | Calidad | Costos de cálculo local independientes del total de usuarios; gateway futuro escalable con límites. |
| RNF-010 | TalkBack, escalado de fuente, contraste y navegación accesible probados. | Calidad | TalkBack, escalado de fuente, contraste y navegación accesible probados. |
| RNF-011 | Strings localizados; español inicial, inglés futuro. | Calidad | Strings localizados; español inicial, inglés futuro. |
| RNF-012 | minSdk 29 / Android 10 como hipótesis; targetSdk y versiones según requisitos vigentes de Play. | Calidad | minSdk 29 / Android 10 como hipótesis; targetSdk y versiones según requisitos vigentes de Play. |
| RNF-013 | Sin cloud obligatorio ni gasto variable de inferencia en MVP. | Calidad | Sin cloud obligatorio ni gasto variable de inferencia en MVP. |
| RNF-014 | Sustitución de proveedor sin cambios en dominio. | Calidad | Sustitución de proveedor sin cambios en dominio. |
| RNF-015 | Idempotencia de cronogramas, alarmas, confirmaciones y recuperación. | Calidad | Idempotencia de cronogramas, alarmas, confirmaciones y recuperación. |
| RNF-016 | Cero activaciones de pautas no verificadas en pruebas. | Calidad | Cero activaciones de pautas no verificadas en pruebas. |
| RNF-017 | Recuperación consistente después de fallo, reboot y cambios de permisos. | Calidad | Recuperación consistente después de fallo, reboot y cambios de permisos. |
| RNF-018 | Independencia de modelos, agentes y herramientas de orquestación. | Calidad | Independencia de modelos, agentes y herramientas de orquestación. |
| RNF-019 | Datos privados en almacenamiento interno; protección y cifrado según threat model, claves Keystore y política de backup/borrado verificadas. | Calidad | Datos privados en almacenamiento interno; protección y cifrado según threat model, claves Keystore y política de backup/borrado verificadas. |
| RNF-020 | Telemetría mínima, sin información sensible; consentimiento cuando aplique. | Calidad | Telemetría mínima, sin información sensible; consentimiento cuando aplique. |
