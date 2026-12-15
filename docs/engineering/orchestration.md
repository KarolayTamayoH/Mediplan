# Orquestación

Antes de delegar, inspeccionar en Orca los agentes habilitados, perfiles y argumentos efectivos sin exponer configuración privada. Verificar sandbox y aprobaciones de cada CLI, acceso mínimo de red y archivos, autenticación confirmada por el titular y cuotas dentro de acceso existente. Los flags de bypass y la delegación anidada quedan fuera de los perfiles. Un worktree separa cambios Git. La frontera de seguridad la aplica el sistema al proceso.

El coordinador fija commit base, rutas, criterios, requisitos, dependencias, presupuesto y revisor. Tras preflight, usa el flujo de Run, tarea y Dispatch documentado por `orca skills get orchestration`. La ayuda de 1.4.237 admite `worker-start --task <id> --worktree new-child --base-branch <ref> --agent <id> --setup skip`. Leer la referencia de placement antes de usarlo. Liberar olas de hasta dos trabajadores cuando acepten dependencias. Cada archivo tiene un dueño. Un cambio de contrato bloquea las tareas consumidoras hasta revisar el alcance.

El handoff identifica tarea, base, diff, resultados de comandos, criterios, riesgos y bloqueos. Validar el `worker_done` del Dispatch activo antes de aceptar el resultado y liberar el recurso. Un estado incierto exige diagnóstico. Máximo dos reintentos después de comprobar que el intento anterior terminó. Usar una sesión distinta para revisar cada entrega.

Objetivo por intento acotado: 8.000 tokens de entrada y 2.000 de salida donde haya medición. Pasar extractos y referencias, revisar diffs, hacer comprobaciones deterministas con scripts y reservar razonamiento más costoso para requisitos críticos. Costo incremental autorizado US$0. Al agotar cuota, pausar o reasignar dentro del acceso existente.

Codex y OpenCode consumen los mismos artefactos en Git. Gemini queda como revisor opcional sujeto a elegibilidad. El flujo secuencial conserva los mismos contratos cuando un perfil carece de evidencia de seguridad o cuota.
