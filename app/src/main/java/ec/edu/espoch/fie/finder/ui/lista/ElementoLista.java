package ec.edu.espoch.fie.finder.ui.lista;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

import ec.edu.espoch.fie.finder.data.Espacio;

/** Fila de la lista clasificada: encabezado de bloque o espacio. */
final class ElementoLista {

    static final int TIPO_ENCABEZADO = 0;
    static final int TIPO_ESPACIO = 1;

    final int tipoVista;
    @Nullable
    final String bloque;
    @Nullable
    final Espacio espacio;

    private ElementoLista(int tipoVista, @Nullable String bloque, @Nullable Espacio espacio) {
        this.tipoVista = tipoVista;
        this.bloque = bloque;
        this.espacio = espacio;
    }

    /** Clave unica para comparar filas entre dos resultados de busqueda. */
    @NonNull
    String clave() {
        return espacio != null ? "e" + espacio.getIdentificador() : "b" + bloque;
    }

    /**
     * Agrupa los espacios (ya ordenados por bloque) insertando un encabezado cada
     * vez que cambia el bloque o edificio.
     */
    @NonNull
    static List<ElementoLista> agrupar(@NonNull List<Espacio> espacios) {
        List<ElementoLista> filas = new ArrayList<>();
        String bloqueActual = null;
        for (Espacio e : espacios) {
            if (!e.getBloqueEdificio().equals(bloqueActual)) {
                bloqueActual = e.getBloqueEdificio();
                filas.add(new ElementoLista(TIPO_ENCABEZADO, bloqueActual, null));
            }
            filas.add(new ElementoLista(TIPO_ESPACIO, null, e));
        }
        return filas;
    }
}
