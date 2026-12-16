# ESPOCH Finder

Aplicación Android nativa para ubicar aulas y laboratorios de la Facultad de Informática y Electrónica (FIE) de la ESPOCH. Consulta el catálogo sin internet desde una base SQLite local y abre la ruta a pie en Google Maps.

Proyecto de la asignatura Gestión de Proyectos TI – Grupo 10 (David Tenelema, Diego Santana, Dennys Tipan).

Versión actual: 1.2.0.

## Catálogo

93 espacios en 8 bloques, todos con coordenadas: 50 aulas, 35 laboratorios y 8 de otro tipo (oficinas, salas de docentes, clubes y cuartos técnicos).

| Bloque | Espacios | Latitud | Longitud |
|---|---|---|---|
| Edificio de Ciencias | 27 | -1.6558670 | -78.6748960 |
| Modular de Aulas | 14 | -1.6553850 | -78.6761450 |
| Edificio de Electrónica y Automatización | 5 | -1.6557751 | -78.6765401 |
| Edificio de Diseño Gráfico | 6 | -1.6565968 | -78.6764654 |
| Talleres de Diseño Gráfico | 3 | -1.6552433 | -78.6764979 |
| Edificio de Telecomunicaciones | 11 | -1.6554224 | -78.6776219 |
| Modular de Sistemas (Abejita) | 10 | -1.6560693 | -78.6792989 |
| Facultad de Informática y Electrónica (FIE) | 17 | -1.6563024 | -78.6757830 |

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
