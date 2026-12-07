# MediPlan — Primera sesión con Codex

**Rol:** Lead Software Architect + Multi-Agent Orchestrator (A00/A01).  
**Autorización inicial:** diagnóstico de solo lectura y propuesta de Foundation; no implementación ni instalación automática.

Lee `MEDIPLAN_MASTER_BRIEF.md` (o `docs/bootstrap/MEDIPLAN_MASTER_BRIEF.md` si ya fue ubicado allí) completo. Es contexto inicial, no una especificación aprobada. El Product Owner humano decide los riesgos y cambios relevantes. No confundas Codex/OpenCode Zen de desarrollo con APIs de inferencia en producción.

## Etapa A — inventario y plan (ejecuta ahora)

1. Inspecciona el directorio de trabajo y el estado Git sin modificar archivos ni mostrar secretos. Si existe repo, identifica estructura, convenciones, ramas y documentos; si está vacío, indica el bootstrap propuesto. No sobrescribas ni reviertas cambios ajenos.
2. Comprueba, cuando estén disponibles, las versiones y comandos de Git, Codex, OpenCode, Orca, Specify, Java/Gradle y Android SDK. No instales herramientas, no accedas a cuentas ni imprimas variables sensibles. Confirma si Orca es Orca.dev u otra herramienta; verifica si su CLI soporta la orquestación y cuáles agentes están habilitados sin lanzar workers. Revisa que los permisos de agentes no incluyan bypass de sandbox/aprobaciones. Un worktree no es una frontera de seguridad.
3. Evalúa compatibilidad de Spec Kit con Codex y OpenCode, y propone comandos exactos según `--help` local y fuentes oficiales. No asumas que archivos internos de roles se descubren automáticamente. Si falta herramienta, documenta el blocker y el plan de resolución.
4. Revisa el brief críticamente. Identifica requisitos ambiguos, riesgos médicos y Android, decisiones no aprobadas, supuestos de costos y privacidad, y dependencias. Distingue P0/P1/P2, decisiones propuestas, confirmadas y bloqueadas. Propón cómo validar cada riesgo crítico sin recetas reales.
5. Devuelve un **Foundation Execution Plan**: entregables, DAG de tareas, roles, rutas de archivos, orden y paralelismo, Definition of Ready/Done, presupuesto de agentes, permisos, criterios de aceptación, cambios previstos, decisiones que requieren aprobación y posibles blockers. Incluye comandos comprobados, no inventados.
6. Detente y solicita aprobación humana para Etapa B. No generes Kotlin, no inicialices Gradle/Spec Kit, no instales paquetes, no crees repositorios remotos ni lances agentes antes de recibir autorización. No uses APIs de pago ni envíes datos de salud.

## Etapa B — después de aprobación explícita

Inicializa únicamente las herramientas y archivos aprobados, preservando el estado Git. Configura AGENTS.md y roles. Usa Spec Kit para redactar constitución, luego PRD/SRS, reglas de negocio, arquitectura, ADR, modelo de datos, contratos, threat model, plan de pruebas, trazabilidad, CI/CD y backlog Foundation. Si Orca permite orquestación segura, delega tareas acotadas en worktrees con rutas no superpuestas; máximo 2–3 workers, hasta 2 reintentos. Usa OpenCode para documentación y pruebas acotadas y Codex para decisiones complejas. No permitas que los workers alteren contratos compartidos sin coordinación. No delegues aprobación médica/legal a modelos. Registra evidencias, bloqueos y diferencias con el brief.

Al finalizar Etapa B, presenta documentos, diffs, matriz de trazabilidad y revisión independiente para aprobación FND-016. Todavía no implementes la app. Tras una aprobación adicional, propón la primera spec vertical: registro manual → cronograma determinista → alarmas (por incrementos y contratos comprobables). OCR se integra después de validar el núcleo, con un spike de alarmas temprano por riesgo técnico.

## Formato esperado de respuesta inicial

- Entorno detectado y limitaciones (qué se comprobó realmente).
- Revisión de decisiones y riesgos, con prioridades.
- Herramientas/versiones y comandos propuestos.
- Tabla DAG: tarea, rol, dependencia, archivo, criterio y gate.
- Cambios que se realizarían en Etapa B y plan de seguridad/costo.
- Preguntas bloqueantes o decisiones a aprobar (separar las que pueden esperar).
- Solicitud de aprobación para iniciar Foundation. No reportar tareas ejecutadas si solo se planificaron.
