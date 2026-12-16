package ec.edu.espoch.fie.finder.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Construye la clausula WHERE parametrizada para la consulta clasificada de
 * espacios (LP-06) y el filtrado dinamico (LP-07). Es una clase pura, sin
 * dependencias de Android, para poder probarla con pruebas unitarias.
 */
public final class ConsultaEspacios {

    @Nullable
    private final String seleccion;
    @NonNull
    private final String[] argumentos;

    private ConsultaEspacios(@Nullable String seleccion, @NonNull String[] argumentos) {
        this.seleccion = seleccion;
        this.argumentos = argumentos;
    }

    /**
     * @param texto  texto libre a buscar en nombre, bloque o piso (puede ser nulo o vacio)
     * @param tipo   categoria a filtrar, o {@code null} para todas
     * @param bloque bloque o edificio exacto, o {@code null} para todos
     */
    @NonNull
    public static ConsultaEspacios construir(@Nullable String texto,
                                             @Nullable TipoEspacio tipo,
                                             @Nullable String bloque) {
        List<String> condiciones = new ArrayList<>();
        List<String> args = new ArrayList<>();

        if (tipo != null) {
            condiciones.add(EspacioContrato.COL_TIPO + " = ?");
            args.add(tipo.getValorBd());
        }
        if (bloque != null && !bloque.trim().isEmpty()) {
            condiciones.add(EspacioContrato.COL_BLOQUE + " = ?");
            args.add(bloque);
        }
        String limpio = texto == null ? "" : texto.trim();
        if (!limpio.isEmpty()) {
            String patron = "%" + escaparLike(limpio) + "%";
            condiciones.add("(" + EspacioContrato.COL_NOMBRE + " LIKE ? ESCAPE '\\' OR "
                    + EspacioContrato.COL_BLOQUE + " LIKE ? ESCAPE '\\' OR "
                    + EspacioContrato.COL_PISO + " LIKE ? ESCAPE '\\')");
            args.add(patron);
            args.add(patron);
            args.add(patron);
        }

        String seleccion = condiciones.isEmpty() ? null : String.join(" AND ", condiciones);
        return new ConsultaEspacios(seleccion, args.toArray(new String[0]));
    }

    /** Escapa los comodines de LIKE para que el texto del usuario se busque literal. */
    @NonNull
    static String escaparLike(@NonNull String texto) {
        return texto.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }

    @Nullable
    public String getSeleccion() {
        return seleccion;
    }

    @NonNull
    public String[] getArgumentos() {
        return argumentos.clone();
    }
}
