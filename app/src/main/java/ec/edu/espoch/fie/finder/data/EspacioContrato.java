package ec.edu.espoch.fie.finder.data;

/** Nombres de tabla y columnas de la base local (diccionario de datos, Anexo D.2). */
public final class EspacioContrato {

    public static final String TABLA = "espacio";
    public static final String COL_ID = "identificador";
    public static final String COL_TIPO = "tipo";
    public static final String COL_NOMBRE = "nombre_oficial";
    public static final String COL_BLOQUE = "bloque_edificio";
    public static final String COL_PISO = "piso";
    public static final String COL_LATITUD = "latitud";
    public static final String COL_LONGITUD = "longitud";
    public static final String COL_CAPACIDAD = "capacidad";
    public static final String COL_PROYECTOR = "tiene_proyector";
    public static final String COL_CATEGORIA = "categoria";
    public static final String COL_FUNCION = "funcion";

    /** Orden del catalogo: por bloque y luego por nombre (lista clasificada, RF-01). */
    public static final String ORDEN_CATALOGO =
            COL_BLOQUE + " COLLATE NOCASE, " + COL_NOMBRE + " COLLATE NOCASE";

    private EspacioContrato() {
    }
}
