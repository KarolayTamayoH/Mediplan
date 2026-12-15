# Contratos propuestos

| Operación | Entrada / salida | Invariantes |
|---|---|---|
| Extraer | Imagen de trabajo → borrador con evidencia, campos desconocidos y estado | Un proveedor jamás construye un plan verificado. Limitar tamaño, cancelar y distinguir ilegible, no soportado y fallo. |
| Verificar | Borrador manual u OCR + confirmaciones → plan verificado o lista de bloqueos | Validar evidencia, pauta, tiempo y campos críticos. Edición invalida la verificación afectada. |
| Generar | Plan verificado y contexto temporal → tomas ordenadas o error | Determinismo, IDs estables en la misma revisión, límites verificables. |
| Reconciliar | Estado deseado por ID y revisión → resultados por alerta | Idempotencia, cancelación obsoleta y reporte de fallos recuperables o permisos ausentes. |
| Borrar | Alcance local explícito y confirmado → estado de borrado | Retirar temporales y datos vinculados autorizados y reconciliar alertas aunque se reintente. |

Errores tipados y sin contenido médico en diagnóstico técnico. Un futuro adaptador remoto pasa la misma validación e incluye esquema versionado, límites de tiempo y tamaño, revocación y corte de uso.
