package ec.edu.espoch.fie.finder.ui.inicio;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.chip.Chip;

import ec.edu.espoch.fie.finder.R;
import ec.edu.espoch.fie.finder.data.EspacioRepository;
import ec.edu.espoch.fie.finder.data.TipoEspacio;
import ec.edu.espoch.fie.finder.ui.lista.ListaActivity;
import ec.edu.espoch.fie.finder.util.InsetsUtil;

/**
 * Pantalla de Inicio (LP-04). Presenta la aplicacion, el total de espacios
 * disponibles sin conexion y los accesos al catalogo clasificado.
 */
public class InicioActivity extends AppCompatActivity {

    private EspacioRepository repositorio;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        // Iconos claros en la barra de estado: se dibuja sobre la foto de portada.
        EdgeToEdge.enable(this, SystemBarStyle.dark(Color.TRANSPARENT));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);
        InsetsUtil.aplicarPadding(findViewById(R.id.scrollInicio), false, true);

        repositorio = EspacioRepository.obtener(this);

        findViewById(R.id.btnExplorar).setOnClickListener(v -> abrirLista(null));

        View accesoAulas = findViewById(R.id.accesoAulas);
        View accesoLabs = findViewById(R.id.accesoLaboratorios);
        View accesoOtros = findViewById(R.id.accesoOtros);
        configurarAcceso(accesoAulas, R.drawable.ic_aula, R.string.inicio_aulas, TipoEspacio.AULA);
        configurarAcceso(accesoLabs, R.drawable.ic_laboratorio, R.string.inicio_laboratorios,
                TipoEspacio.LABORATORIO);
        configurarAcceso(accesoOtros, R.drawable.ic_otro, R.string.inicio_otros, TipoEspacio.OTRO);

        TextView tvVersion = findViewById(R.id.tvVersion);
        tvVersion.setText(getString(R.string.inicio_version, obtenerVersion()));

        cargarTotal();
        cargarCantidad(accesoAulas, TipoEspacio.AULA);
        cargarCantidad(accesoLabs, TipoEspacio.LABORATORIO);
        cargarCantidad(accesoOtros, TipoEspacio.OTRO);
    }

    private void configurarAcceso(View tarjeta, @DrawableRes int icono, @StringRes int titulo,
                                  TipoEspacio tipo) {
        ((ImageView) tarjeta.findViewById(R.id.ivIcono)).setImageResource(icono);
        ((TextView) tarjeta.findViewById(R.id.tvTitulo)).setText(titulo);
        ((TextView) tarjeta.findViewById(R.id.tvCantidad)).setText("");
        tarjeta.setOnClickListener(v -> abrirLista(tipo));
    }

    private void cargarTotal() {
        Chip chipTotal = findViewById(R.id.chipTotal);
        repositorio.contar(null, total -> {
            if (isDestroyed()) return;
            chipTotal.setText(getResources().getQuantityString(
                    R.plurals.inicio_total_espacios, total, total));
        });
    }

    private void cargarCantidad(View tarjeta, TipoEspacio tipo) {
        repositorio.contar(tipo, total -> {
            if (isDestroyed()) return;
            ((TextView) tarjeta.findViewById(R.id.tvCantidad)).setText(String.valueOf(total));
        });
    }

    private void abrirLista(@Nullable TipoEspacio tipo) {
        startActivity(ListaActivity.crearIntent(this, tipo));
    }

    private String obtenerVersion() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (Exception e) {
            return "";
        }
    }
}
