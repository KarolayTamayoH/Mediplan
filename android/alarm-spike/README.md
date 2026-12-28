# Prueba de alarmas en un teléfono Android

La aplicación de depuración independiente usa el paquete `pe.mediplan.alarmspike`. Cada ejecución programa recordatorios ficticios. El primer evento se programa tras el intervalo indicado y el principal 600 segundos después. Ambos usan `setExactAndAllowWhileIdle` con `RTC_WAKEUP`. Cada ejecución reemplaza los avisos anteriores.

## Compilar y conectar el teléfono

Con JDK 17 y SDK 36 configurados, ejecutar desde `android/`:

```sh
./gradlew -PwithAlarmSpike=true :alarm-spike:assembleDebug
```

En el teléfono, habilitar la depuración USB, conectarlo con un cable de datos y aceptar la autorización de esta Mac. Usar un solo teléfono por USB con Android 10 o posterior. En Android 12 o posterior aplica el caso de permiso de alarmas exactas, y en Android 13 o posterior el caso de permiso de notificaciones. Verificar que ADB lo muestre como `device`.

```sh
adb devices
adb -d install -r alarm-spike/build/outputs/apk/debug/alarm-spike-debug.apk
adb -d logcat -v threadtime -s MediPlanAlarmSpike:I
```

Abre MediPlan Alarm Spike y concede los permisos desde sus botones. En el Redmi probado, HyperOS rechazó conceder notificaciones con `pm grant` y la lectura de AppOps no reflejó la denegación de alarmas exactas confirmada por la app.

## Ejecutar la matriz

En la app, toca **Programar ambos avisos de prueba**. El preaviso queda a 60 segundos. Para comparar la alarma principal a la misma hora relativa, toca **Programar solo la alarma principal**.

- **Control.** Esperar ambos avisos. Registrar si cada aviso fue visible o audible y contrastarlo con la marca de recepción de la app.
- **Doze.** Acordar la ventana de prueba con la persona usuaria, pues el reposo forzado puede retrasar otros avisos. Configurar una salida automática en el dispositivo antes de forzar el modo. Tras programar y antes del primer aviso, ejecutar `adb -d shell dumpsys deviceidle force-idle deep` y confirmar `IDLE` con `adb -d shell dumpsys deviceidle get deep`. Al finalizar, ejecutar `adb -d shell dumpsys deviceidle unforce` y verificar que `adb -d shell dumpsys deviceidle get force` devuelva `false`. Para la variante con un solo aviso, usa el botón **Programar solo la alarma principal**.
- **Alarmas exactas.** Desactivar el permiso solo para MediPlan Alarm Spike desde Ajustes antes de programar y comprobar `start_exact_denied`. En una prueba separada, revocarlo después de programar y comprobar si las alertas pendientes se cancelan. Restaurar el permiso desde Ajustes.
- **Notificaciones.** Desactivar las notificaciones solo para MediPlan Alarm Spike desde Ajustes y programar. Buscar `received` y `notification_denied` para el mismo aviso. Restaurar las notificaciones desde Ajustes.
- **Reinicio.** Programar ambos avisos desde la app y reiniciar de inmediato mediante `adb -d reboot`. Esperar al arranque y desbloquear si corresponde. Recuperar los registros con `adb -d logcat -d -s MediPlanAlarmSpike:I`. Comparar `boot_expired` y `boot_scheduled` contra los tiempos previstos. Para probar un preaviso vencido durante el apagado, apagar el teléfono tras programar, esperar hasta que venza el preaviso y encenderlo antes de la alarma principal. Coordinar el reinicio con la persona que usa el teléfono.

Agrupar los eventos por `run` y `alert`. Calcular el retraso como `received.actual_ms - planned_ms`. `notification_submitted` registra que la aplicación solicitó publicar la notificación. Confirmar la publicación mediante la observación de Android y registrar ambas mediciones por separado. El umbral, las repeticiones y los datos por registrar figuran en [el plan del spike](../../docs/engineering/alarm-spike.md).
