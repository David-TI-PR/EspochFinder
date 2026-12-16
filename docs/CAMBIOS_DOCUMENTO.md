# Cambios para el documento del proyecto (v1.1 → v1.2)

Este archivo resume lo que cambió en la app ESPOCH Finder (versión 1.2.0, código de versión 3) y lo que hay que actualizar en el documento consolidado ("Avance_Proyecto_ESPOCH_Finder_Grupo10").

## 1. Estado de los elementos de la Lista de Producto

| LP | Qué pide el documento | Dónde está en el código | Estado |
|---|---|---|---|
| LP-03 | Proyecto Java, API 28+ y repositorio GitHub | `app/build.gradle.kts` (`minSdk = 28`, paquete `ec.edu.espoch.fie.finder`); https://github.com/David-TI-PR/EspochFinder | Hecho (falta agregar a los otros dos integrantes) |
| LP-04 | Pantallas Inicio, Lista y Detalle | `ui/inicio/InicioActivity`, `ui/lista/ListaActivity`, `ui/detalle/DetalleActivity` | Hecho |
| LP-05 | SQLite precargada, offline | `assets/db/espacios_fie.sql` + `data/EspacioDbHelper` | Hecho |
| LP-06 | Consulta clasificada por bloque y categoría | `data/EspacioRepository.buscar()` + `ConsultaEspacios` | Hecho |
| LP-07 | Filtro dinámico y aviso sin coincidencias | Búsqueda instantánea, chips y desplegable de bloque en `ListaActivity`; vista "Sin coincidencias" | Hecho |
| LP-08 | "Ver ruta" con Intent explícito en modo peatonal | `util/NavegadorMaps` | Hecho |
| LP-09 | Aviso sin red, sin cierre de la app | `util/ConectividadUtil` + diálogo en `DetalleActivity` | Hecho |

## 2. Anexo C – Manual Técnico

**C.1 Arquitectura (reemplazar el párrafo por el siguiente):** aplicación nativa Android en Java, organizada en tres capas:

```
ec.edu.espoch.fie.finder
├── ui/            Capa de presentación (Activities + layouts XML, Material 3)
│   ├── inicio/    InicioActivity: portada, total de espacios, accesos rápidos
│   ├── lista/     ListaActivity, EspacioAdapter, ElementoLista: catálogo clasificado
│   └── detalle/   DetalleActivity: ficha del espacio y botón "Ver ruta"
├── data/          Capa de datos local (SQLite de solo lectura)
│   ├── EspacioDbHelper     Crea la base a partir de assets/db/espacios_fie.sql
│   ├── EspacioRepository   Consultas en un hilo de fondo; resultados en el hilo principal
│   ├── ConsultaEspacios    Filtros parametrizados (texto, tipo, bloque)
│   ├── EspacioContrato     Nombres de tabla y columnas
│   └── Espacio, TipoEspacio  Modelo
└── util/          Capa de enlace externo
    ├── NavegadorMaps       Intent explícito a Google Maps (modo a pie)
    ├── ConectividadUtil    Detección de Wi-Fi / datos móviles
    └── InsetsUtil          Márgenes para pantalla completa (Android 15+)
```

**C.2 Herramientas (añadir filas):**

| Elemento | Especificación |
|---|---|
| Biblioteca de interfaz | Material Components 1.13 (Material 3, tema claro y oscuro con la paleta ESPOCH) |
| Versión de destino | Android 16 (API 36) – mínimo Android 9 (API 28) |
| Optimización | R8 activado en el APK Release |
| Pruebas | JUnit 4 (11 pruebas unitarias) y AndroidX Test (9 pruebas instrumentadas sobre la base real) |

**C.3 Lógica de enrutamiento (texto exacto implementado):**
1. Se verifica la red con `ConnectivityManager` / `NetworkCapabilities` (Wi-Fi, datos móviles o Ethernet con capacidad de internet). Sin red se muestra el diálogo "Sin conexión a internet" con los botones "Entendido" y "Abrir ajustes"; la app no se cierra (RF-02, PF-11).
2. Con red se lanza `Intent.ACTION_VIEW` con la URI `google.navigation:q=<latitud>,<longitud>&mode=w` y el paquete `com.google.android.apps.maps` (RF-01, PF-09/PF-10).
3. Si Google Maps no está instalado, se ofrece abrir `https://www.google.com/maps/dir/?api=1&destination=<lat>,<lng>&travelmode=walking` en el navegador.
4. Si un espacio no tiene coordenadas validadas, el botón "Ver ruta" queda desactivado y se muestra el motivo.

Permiso usado: solo `ACCESS_NETWORK_STATE`. Se retiró `INTERNET` porque la app no se conecta a internet por sí misma.

## 3. Anexo D – Manual de Base de Datos

**D.2 Diccionario de datos – quitar la fila `descripcion_fisica`** (ya no existe en la app; también se menciona en OE-1, apartados 7, 13 y 14, LP-01, B.3 y D.3) **y añadir cuatro filas** al final de la tabla:

| Campo | Tipo | Descripción |
|---|---|---|
| capacidad | Entero | Número aproximado de personas que admite el espacio. |
| tiene_proyector | Entero (0/1) | 1 si el espacio cuenta con proyector; 0 si no. |
| categoria | Texto (opcional) | Categoría propia de los espacios de tipo "otro", por ejemplo "Organización / Club". |
| funcion | Texto (opcional) | Para qué sirve el espacio; solo en los de tipo "otro". |

Restricciones implementadas: `identificador` es clave primaria; `tipo` solo admite `'aula'`, `'laboratorio'` u `'otro'`; `latitud` y `longitud` admiten NULL por si un espacio nuevo aún no tiene coordenada (hoy los 93 la tienen). Hay índices por `bloque_edificio` y por `tipo`.

**D.3 paso 4 (Mantenimiento) – añadir:** después de editar `app/src/main/assets/db/espacios_fie.sql` hay que incrementar `VERSION_BD` en `EspacioDbHelper.java` (y el comentario "Version de datos" del script). Al instalar el nuevo APK la tabla se recrea con los datos actualizados.

## 4. Estado de los datos

- **Coordenadas:** los 93 espacios tienen coordenadas (tabla por bloque en el README). La del Edificio Principal de la FIE es -1.6563024, -78.6757830. Cada bloque tiene una sola coordenada, así que todos sus espacios llevan al mismo punto.
- **Edificio de Ciencias:** 27 espacios, confirmado por el equipo.
- **Clasificación:** 50 aulas, 35 laboratorios y 8 de tipo "otro" (Bodega Electrónica - ERI, Oficina Técnica, Sala de Docentes - TDG, Sala de Profesores 09, GICI - ETEL, Radio Club - ETEL, IEEE - ETEL y Servidores ETEL). Obliga a actualizar RF-01, LP-06 y D.2.

## 5. Anexo B.4 – Capturas

En `docs/capturas/` (emulador, Android 16): Inicio, Lista, Detalle, aviso sin internet, sin coincidencias, filtro "Otros" y ruta a pie en Google Maps (ubicación simulada en el Modular de Sistemas).

## 6. Verificación realizada (16/12/2026, emulador Android 16)

| Caso | Resultado |
|---|---|
| Compilación debug y release (R8) | Correcta |
| 11 pruebas unitarias (URI peatonal, filtros, lector del script) | Aprobadas |
| 9 pruebas instrumentadas sobre la base real | Aprobadas; consulta muy por debajo del límite de 1 s (PF-07) |
| PF-07: catálogo en modo avión | Correcto |
| PF-09/PF-10: "Ver ruta" con red traza la ruta a pie en Google Maps | Correcto (Aula Museo, con ubicación simulada en el campus) |
| PF-11: "Ver ruta" sin red muestra el aviso y la app sigue abierta | Correcto |
| LP-07: búsqueda sin coincidencias muestra el aviso y "Limpiar filtros" | Correcto |
| Modo oscuro y giro de pantalla (se conservan los filtros) | Correcto (versión 1.1.0) |

## 7. Pendiente del equipo (Sprint 4)

1. Pruebas de campo PF-01 a PF-14 en los 3 celulares, incluido uno con Android 9, y cronometraje piloto.
2. Acta RT-01 con las coordenadas contrastadas por un segundo integrante.
3. Aprobación del docente para la categoría "otro" y el retiro de la descripción física.
4. APK Release firmado (LP-12).
