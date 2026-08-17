# Hypatia Kids Digital — Android

Aplicación Android del MVP educativo, construida con Kotlin y Jetpack Compose.

## Requisitos

- JDK 21
- Android SDK Platform 35
- Android Build Tools 35.0.0

## Compilar

```bash
./gradlew assembleDebug
```

El APK se genera en `app/build/outputs/apk/debug/app-debug.apk`.

## Probar en un dispositivo físico

Activa la depuración USB, conecta el teléfono y ejecuta:

```bash
adb devices
./gradlew installDebug
```

La URL del sitio web se mantiene en `HypatiaContent.websiteUrl`. Antes de probar
el enlace desde un teléfono físico debe sustituirse por una URL accesible desde
ese dispositivo; `127.0.0.1` apunta al propio teléfono.
