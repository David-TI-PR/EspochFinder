package ec.edu.espoch.fie.finder.data;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;

import ec.edu.espoch.fie.finder.R;

/**
 * Categoria de un espacio academico (campo {@code tipo} del Anexo D, base de la
 * clasificacion del requisito RF-01).
 */
public enum TipoEspacio {
    AULA("aula", R.string.tipo_aula, R.drawable.ic_aula),
    LABORATORIO("laboratorio", R.string.tipo_laboratorio, R.drawable.ic_laboratorio),
    /** Oficinas, salas de docentes, clubes y cuartos tecnicos. */
    OTRO("otro", R.string.tipo_otro, R.drawable.ic_otro);

    private final String valorBd;
    @StringRes
    private final int etiqueta;
    @DrawableRes
    private final int icono;

    TipoEspacio(String valorBd, @StringRes int etiqueta, @DrawableRes int icono) {
        this.valorBd = valorBd;
        this.etiqueta = etiqueta;
        this.icono = icono;
    }

    /** Valor almacenado en la columna {@code tipo} de SQLite. */
    @NonNull
    public String getValorBd() {
        return valorBd;
    }

    @StringRes
    public int getEtiqueta() {
        return etiqueta;
    }

    @DrawableRes
    public int getIcono() {
        return icono;
    }

    /** Convierte el valor de la base al enum; devuelve {@code null} si no es valido. */
    @Nullable
    public static TipoEspacio desdeValorBd(@Nullable String valor) {
        for (TipoEspacio tipo : values()) {
            if (tipo.valorBd.equals(valor)) {
                return tipo;
            }
        }
        return null;
    }
}
