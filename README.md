# ESPOCH Finder

Aplicación Android nativa para ubicar aulas y laboratorios de la Facultad de Informática y Electrónica (FIE) de la ESPOCH. Consulta el catálogo sin internet desde una base SQLite local y abre la ruta a pie en Google Maps.

Proyecto de la asignatura Gestión de Proyectos TI – Grupo 10 (David Tenelema, Diego Santana, Dennys Tipan).

## Requisitos

- Android Studio con JDK 21
- Dispositivo o emulador con Android 9.0 (API 28) o superior
- Google Maps instalado en el dispositivo para la función "Ver ruta"

## Compilar y probar

```
./gradlew assembleDebug             # APK de depuración
./gradlew testDebugUnitTest         # pruebas unitarias
./gradlew connectedDebugAndroidTest # pruebas sobre la base real (requiere emulador o celular)
./gradlew assembleRelease           # APK Release con R8 (firmar con el keystore del equipo)
```

## Estructura

- `app/src/main/java/ec/edu/espoch/fie/finder/ui` – pantallas Inicio, Lista y Detalle
- `app/src/main/java/ec/edu/espoch/fie/finder/data` – acceso a SQLite
- `app/src/main/java/ec/edu/espoch/fie/finder/util` – Google Maps, red e insets
- `app/src/main/assets/db/espacios_fie.sql` – catálogo precargado (editar aquí los datos)

## Actualizar el catálogo

1. Editar `app/src/main/assets/db/espacios_fie.sql` (una sentencia por línea, terminada en `;`).
2. Incrementar `VERSION_BD` en `data/EspacioDbHelper.java`.
3. Generar un nuevo APK.

Los cambios pendientes para el documento del proyecto están en [docs/CAMBIOS_DOCUMENTO.md](docs/CAMBIOS_DOCUMENTO.md).
