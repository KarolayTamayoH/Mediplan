# BOOT-001 · Bootstrap Android

| Componente | Versión |
|---|---|
| JDK de build y toolchain | 17, Temurin en CI |
| Gradle Wrapper | 8.14.6, distribución fijada por SHA-256 |
| Android Gradle Plugin | 8.13.2 |
| Kotlin JVM | 2.3.0 |
| SDK de compilación y target | API 36 |
| Build Tools | 36.0.0 |
| SDK mínimo provisional | API 29, sujeto a validación de dispositivos |

`android/app` ensambla el APK de depuración y depende de `android/core/domain`, un módulo Kotlin JVM. El APK de bootstrap tiene manifiesto, nombre de aplicación y backup desactivado. La pantalla inicial y las funciones de producto corresponden a sus specs. El identificador `pe.mediplan.app` es provisional antes de publicación.

Con JDK 17 y las herramientas del SDK disponibles, instalar la plataforma `platforms;android-36` y `build-tools;36.0.0`. Configurar `JAVA_HOME` y `ANDROID_HOME` según la instalación local. Desde la raíz:

```sh
cd android
./gradlew --no-daemon :app:assembleDebug :app:lintDebug :core:domain:check
```

El APK de depuración se escribe en `android/app/build/outputs/apk/debug/`. El workflow `.github/workflows/ci.yml` ejecuta los mismos checks en PR y valida el wrapper. El módulo de dominio queda listo para incorporar pruebas al implementar su primera spec.

El job de secretos ejecuta Gitleaks 8.30.1 sobre el historial de Git, con checksum, redacción y fallo ante hallazgos. CI solo necesita lectura y el checkout descarta sus credenciales. No hay configuración de firma de release ni publicación. H00 administra la obligatoriedad de los checks según el plan de GitHub.

## Evidencia local

El build, Lint y `core:domain:check` terminaron correctamente en macOS ARM64 con Temurin 17.0.21.1 y SDK temporal, incluida una repetición en modo offline. Android Lint reportó cero errores y cuatro avisos sobre versiones más recientes y el icono pendiente. Gradle emitió un aviso de versión del XML del SDK. El manifiesto incorpora reglas de exclusión de backup y transferencia. Su comportamiento en dispositivos queda para las pruebas de privacidad.

Gitleaks pasó sobre historial y una copia de los archivos candidatos a versionar, y bloqueó un token sintético en una prueba aislada. La CI queda configurada localmente, pendiente de una ejecución en GitHub.
