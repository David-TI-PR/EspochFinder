# Cambios para el documento del proyecto (v1.1 → v1.2)

Este archivo resume lo que cambió en la app ESPOCH Finder (versión 1.1.0, código de versión 2) y lo que hay que actualizar en el documento consolidado ("Avance_Proyecto_ESPOCH_Finder_Grupo10").

## 1. Estado de los elementos de la Lista de Producto

| LP | Qué pide el documento | Dónde está en el código | Estado |
|---|---|---|---|
| LP-03 | Proyecto Java, API 28+ | `app/build.gradle.kts` (`minSdk = 28`, paquete `ec.edu.espoch.fie.finder`) | Hecho |
| LP-04 | Pantallas Inicio, Lista y Detalle | `ui/inicio/InicioActivity`, `ui/lista/ListaActivity`, `ui/detalle/DetalleActivity` | Hecho |
| LP-05 | SQLite precargada, offline | `assets/db/espacios_fie.sql` + `data/EspacioDbHelper` | Hecho (datos con pendientes, ver sección 4) |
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
| Pruebas | JUnit 4 (11 pruebas unitarias) y AndroidX Test (6 pruebas instrumentadas sobre la base real) |

**C.3 Lógica de enrutamiento (texto exacto implementado):**
1. Se verifica la red con `ConnectivityManager` / `NetworkCapabilities` (Wi-Fi, datos móviles o Ethernet con capacidad de internet). Sin red se muestra el diálogo "Sin conexión a internet" con los botones "Entendido" y "Abrir ajustes"; la app no se cierra (RF-02, PF-11).
2. Con red se lanza `Intent.ACTION_VIEW` con la URI `google.navigation:q=<latitud>,<longitud>&mode=w` y el paquete `com.google.android.apps.maps` (RF-01, PF-09/PF-10).
3. Si Google Maps no está instalado, se ofrece abrir `https://www.google.com/maps/dir/?api=1&destination=<lat>,<lng>&travelmode=walking` en el navegador.
4. Si un espacio no tiene coordenadas validadas, el botón "Ver ruta" queda desactivado y se muestra el motivo.

Permiso usado: solo `ACCESS_NETWORK_STATE`. Se retiró `INTERNET` porque la app no se conecta a internet por sí misma.

## 3. Anexo D – Manual de Base de Datos

**D.2 Diccionario de datos – añadir dos filas** al final de la tabla:

| Campo | Tipo | Descripción |
|---|---|---|
| capacidad | Entero | Número aproximado de personas que admite el espacio. |
| tiene_proyector | Entero (0/1) | 1 si el espacio cuenta con proyector; 0 si no. |

Restricciones implementadas: `identificador` es clave primaria; `tipo` solo admite `'aula'` o `'laboratorio'`; `latitud` y `longitud` admiten NULL mientras la coordenada esté pendiente del acta RT-01. Hay índices por `bloque_edificio` y por `tipo`.

**D.3 paso 4 (Mantenimiento) – añadir:** después de editar `app/src/main/assets/db/espacios_fie.sql` hay que incrementar `VERSION_BD` en `EspacioDbHelper.java` (y el comentario "Version de datos" del script). Al instalar el nuevo APK la tabla se recrea con los datos actualizados.

## 4. Pendientes de datos (antes de las pruebas de campo)

1. **Coordenadas de la FIE (17 espacios, identificadores 77 a 93):** están en NULL y marcadas con `-- TODO RT-01` en el script. Hasta que se completen, su botón "Ver ruta" aparece desactivado.
2. **`descripcion_fisica`:** los 93 registros tienen un texto provisional ("Referencia física pendiente de levantamiento en campo (acta RT-01)."). Hay que reemplazarlo por la referencia real (pasillo, acceso o punto cercano).
3. **Clasificación por tipo:** el documento solo admite aula o laboratorio. Los siguientes espacios no son ni lo uno ni lo otro y quedaron como "aula": Bodega Electrónica - ERI, Oficina Técnica, Sala de Docentes - TDG, GICI- ETEL, Radio Club - ETEL, Servidores ETEL, Sala de Profesores 09 e IEEE - ETEL. El equipo debe decidir si se reclasifican, si se retiran del catálogo o si se añade una categoría (lo que obliga a actualizar RF-01 y D.2).
4. Cada bloque tiene una sola coordenada (acceso exterior), tal como indica D.3. Todas las aulas del mismo bloque llevan al mismo punto.

## 5. Anexo B.4 – Capturas

Las capturas del Manual de Usuario deben tomarse de nuevo: la interfaz cambió por completo (Inicio con portada, Lista con buscador y filtros, Detalle con tarjetas y botón "Ver ruta").

## 6. Verificación realizada (10/12/2026, emulador Android 16)

| Caso | Resultado |
|---|---|
| Compilación debug y release (R8) | Correcta |
| 11 pruebas unitarias (URI peatonal, filtros, lector del script) | Aprobadas |
| 6 pruebas instrumentadas sobre la base real | Aprobadas; consulta completa en unos 30 ms (PF-07, límite 1 s) |
| PF-07: catálogo en modo avión | Correcto |
| PF-09/PF-10: "Ver ruta" con red abre Google Maps en navegación | Correcto |
| PF-11: "Ver ruta" sin red muestra el aviso y la app sigue abierta | Correcto |
| LP-07: búsqueda sin coincidencias muestra el aviso y "Limpiar filtros" | Correcto |
| Modo oscuro y giro de pantalla (se conservan los filtros) | Correcto |

Las pruebas de campo con los 3 celulares del equipo (PF-01 a PF-14) y el cronometraje piloto siguen pendientes, como corresponde al Sprint 4.

Capturas tomadas en el emulador (Android 16): `docs/capturas/` (captura1 a captura5). La de Google Maps en modo peatonal debe tomarse en un celular real con la sesión de Maps configurada.
