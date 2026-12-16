package ec.edu.espoch.fie.finder.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * Espacio academico de la FIE (aula, laboratorio u otro). Modelo inmutable que refleja
 * una fila de la tabla {@code espacio} descrita en el Anexo D.
 */
public final class Espacio {

    private final long identificador;
    private final TipoEspacio tipo;
    private final String nombreOficial;
    private final String bloqueEdificio;
    private final String piso;
    @Nullable
    private final Double latitud;
    @Nullable
    private final Double longitud;
    private final int capacidad;
    private final boolean tieneProyector;
    @Nullable
    private final String categoria;
    @Nullable
    private final String funcion;

    public Espacio(long identificador,
                   @NonNull TipoEspacio tipo,
                   @NonNull String nombreOficial,
                   @NonNull String bloqueEdificio,
                   @NonNull String piso,
                   @Nullable Double latitud,
                   @Nullable Double longitud,
                   int capacidad,
                   boolean tieneProyector,
                   @Nullable String categoria,
                   @Nullable String funcion) {
        this.identificador = identificador;
        this.tipo = tipo;
        this.nombreOficial = nombreOficial;
        this.bloqueEdificio = bloqueEdificio;
        this.piso = piso;
        this.latitud = latitud;
        this.longitud = longitud;
        this.capacidad = capacidad;
        this.tieneProyector = tieneProyector;
        this.categoria = categoria;
        this.funcion = funcion;
    }

    public long getIdentificador() {
        return identificador;
    }

    @NonNull
    public TipoEspacio getTipo() {
        return tipo;
    }

    @NonNull
    public String getNombreOficial() {
        return nombreOficial;
    }

    @NonNull
    public String getBloqueEdificio() {
        return bloqueEdificio;
    }

    @NonNull
    public String getPiso() {
        return piso;
    }

    @Nullable
    public Double getLatitud() {
        return latitud;
    }

    @Nullable
    public Double getLongitud() {
        return longitud;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public boolean tieneProyector() {
        return tieneProyector;
    }

    /** Categoria propia de los espacios de tipo {@link TipoEspacio#OTRO}; nula en el resto. */
    @Nullable
    public String getCategoria() {
        return categoria;
    }

    /** Para que sirve el espacio; solo se informa en los de tipo {@link TipoEspacio#OTRO}. */
    @Nullable
    public String getFuncion() {
        return funcion;
    }

    /** Indica si el espacio ya tiene coordenadas validadas (acta RT-01). */
    public boolean tieneCoordenadas() {
        return latitud != null && longitud != null;
    }
}
