package ec.edu.espoch.fie.finder.util;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Ajusta el padding de las vistas para que el contenido no quede debajo de las
 * barras del sistema (pantalla completa / edge-to-edge en Android 15+).
 */
public final class InsetsUtil {

    private InsetsUtil() {
    }

    /**
     * Suma al padding original de la vista los insets laterales y, si se pide,
     * el superior y/o el inferior de las barras del sistema.
     */
    public static void aplicarPadding(@NonNull View vista, boolean superior, boolean inferior) {
        final int izquierda = vista.getPaddingLeft();
        final int arriba = vista.getPaddingTop();
        final int derecha = vista.getPaddingRight();
        final int abajo = vista.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(vista, (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(izquierda + barras.left, arriba + (superior ? barras.top : 0),
                    derecha + barras.right,
                    abajo + (inferior ? barras.bottom : 0));
            return insets;
        });
    }
}
