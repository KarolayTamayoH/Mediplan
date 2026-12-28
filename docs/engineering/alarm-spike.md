# Spike de alarmas Android

## Objetivo

Medir por separado la entrega del preaviso y de la alarma principal con una separación de 10 minutos. Usar una app de prueba aislada o una variante de depuración con recordatorios ficticios. Ejecutar primero en un teléfono Android físico conectado por USB. Registrar la versión real del dispositivo y ampliar la cobertura a otros fabricantes antes de beta.

## Matriz mínima

| Escenario | Acción | Evidencia esperada |
|---|---|---|
| Control | Programar ambas alertas con permisos concedidos | Hora programada, recepción del callback y publicación de la notificación para cada alerta |
| Doze | Programar el mismo par, forzar Doze mediante ADB y verificar el estado idle antes de la primera alerta | Retraso de cada alerta, cuál se publicó durante Doze y cuál llegó al salir |
| Permisos | Denegar y revocar por separado alarmas exactas y notificaciones | Estado detectable, mensaje de degradación y resultado al restaurar el permiso |
| Reinicio | Reiniciar el teléfono de prueba con alertas pendientes y desbloquearlo | Reconciliar únicamente alertas vigentes y registrar duplicados o ausencias |

Ejecutar tres repeticiones por escenario aplicable. Registrar versión de Android, fabricante y modelo, estado de permisos, API de programación, identificador ficticio y marcas de tiempo. Calcular retraso respecto al instante previsto. Usar ±60 segundos como criterio exploratorio y documentar el plazo de observación de una alerta ausente. Registrar entrega al receptor y publicación por separado. Este tamaño de muestra sirve para comparar comportamientos iniciales. El objetivo de confiabilidad del MVP necesita una matriz posterior.

Al terminar cada prueba de Doze, liberar el modo forzado y restaurar el estado simulado de batería. Si el preaviso compite con la alerta principal, medir una variante que priorice la principal y documentar la degradación antes de adoptar un diseño.

[Pruebas de Doze con ADB](https://developer.android.com/training/monitoring-device-state/doze-standby#testing_doze_and_app_standby) · [Programación de alarmas](https://developer.android.com/develop/background-work/services/alarms)

## Entregas y orden

1. Subir Foundation y el bootstrap en la rama de trabajo. Abrir el PR y comprobar el workflow de build, Lint, validación del wrapper y Gitleaks. El APK local y el SDK temporal son artefactos de verificación.
2. Preparar y ejecutar el spike como cambio separado. Adjuntar resultados crudos sin datos personales y una conclusión sobre API, preaviso, degradación y reconciliación.
3. Incorporar los resultados a la primera spec de registro manual, cronograma determinista, alertas e historial. Registrar sonido, vibración y pantalla bloqueada en el primer teléfono y ampliar las pruebas a otros fabricantes antes de beta.
