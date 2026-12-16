package ec.edu.espoch.fie.finder.ui.detalle;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import ec.edu.espoch.fie.finder.R;
import ec.edu.espoch.fie.finder.data.Espacio;
import ec.edu.espoch.fie.finder.data.EspacioRepository;
import ec.edu.espoch.fie.finder.util.ConectividadUtil;
import ec.edu.espoch.fie.finder.util.InsetsUtil;
import ec.edu.espoch.fie.finder.util.NavegadorMaps;

/**
 * Pantalla de Detalle del espacio (LP-04) con el boton "Ver ruta" (LP-08) y la
 * deteccion preventiva de red (LP-09), segun la logica del Anexo C.3.
 */
public class DetalleActivity extends AppCompatActivity {

    private static final String EXTRA_ID = "ec.edu.espoch.fie.finder.extra.ID_ESPACIO";

    @Nullable
    private Espacio espacio;

    @NonNull
    public static Intent crearIntent(@NonNull Context contexto, long identificador) {
        return new Intent(contexto, DetalleActivity.class).putExtra(EXTRA_ID, identificador);
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        View barraInferior = findViewById(R.id.barraInferior);
        View scroll = findViewById(R.id.scrollDetalle);
        InsetsUtil.aplicarPadding(findViewById(R.id.appBar), true, false);
        InsetsUtil.aplicarPadding(barraInferior, false, true);
        // El contenido termina por encima de la barra con el boton.
        barraInferior.addOnLayoutChangeListener((v, l, t, r, b, ol, ot, or, ob) ->
                scroll.setPadding(scroll.getPaddingLeft(), scroll.getPaddingTop(),
                        scroll.getPaddingRight(), v.getHeight()));

        MaterialButton btnVerRuta = findViewById(R.id.btnVerRuta);
        btnVerRuta.setOnClickListener(v -> verRuta());

        long id = getIntent().getLongExtra(EXTRA_ID, -1L);
        EspacioRepository.obtener(this).obtenerPorId(id, resultado -> {
            if (isDestroyed()) return;
            if (resultado == null) {
                Toast.makeText(this, R.string.detalle_no_encontrado, Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            mostrar(resultado);
        });
    }

    private void mostrar(@NonNull Espacio e) {
        espacio = e;
        Chip chipTipo = findViewById(R.id.chipTipo);
        chipTipo.setText(e.getCategoria() != null
                ? e.getCategoria() : getString(e.getTipo().getEtiqueta()));
        chipTipo.setChipIconResource(e.getTipo().getIcono());
        ((TextView) findViewById(R.id.tvNombre)).setText(e.getNombreOficial());

        llenarFila(R.id.filaBloque, R.drawable.ic_bloque, R.string.detalle_bloque, e.getBloqueEdificio());
        llenarFila(R.id.filaPiso, R.drawable.ic_piso, R.string.detalle_piso, e.getPiso());
        View filaFuncion = findViewById(R.id.filaFuncion);
        if (e.getFuncion() != null) {
            llenarFila(R.id.filaFuncion, R.drawable.ic_info, R.string.detalle_funcion, e.getFuncion());
            filaFuncion.setVisibility(View.VISIBLE);
        } else {
            filaFuncion.setVisibility(View.GONE);
        }
        llenarFila(R.id.filaCapacidad, R.drawable.ic_capacidad, R.string.detalle_capacidad,
                getResources().getQuantityString(R.plurals.detalle_capacidad_valor,
                        e.getCapacidad(), e.getCapacidad()));
        llenarFila(R.id.filaProyector, R.drawable.ic_proyector, R.string.detalle_proyector,
                getString(e.tieneProyector() ? R.string.detalle_si : R.string.detalle_no));

        boolean conCoordenadas = e.tieneCoordenadas();
        findViewById(R.id.btnVerRuta).setEnabled(conCoordenadas);
        findViewById(R.id.tvSinCoordenadas).setVisibility(conCoordenadas ? View.GONE : View.VISIBLE);
        findViewById(R.id.contenido).setVisibility(View.VISIBLE);
    }

    private void llenarFila(int idFila, @DrawableRes int icono, @StringRes int etiqueta, String valor) {
        View fila = findViewById(idFila);
        ((ImageView) fila.findViewById(R.id.ivIcono)).setImageResource(icono);
        ((TextView) fila.findViewById(R.id.tvEtiqueta)).setText(etiqueta);
        ((TextView) fila.findViewById(R.id.tvValor)).setText(valor);
    }

    /**
     * Anexo C.3: 1) verificar red; sin red se informa y la app sigue abierta (RF-02).
     * 2) Con red, Intent explicito a Google Maps en modo peatonal (RF-01).
     */
    private void verRuta() {
        if (espacio == null || !espacio.tieneCoordenadas()) {
            return;
        }
        if (!ConectividadUtil.hayConexion(this)) {
            mostrarDialogoSinRed();
            return;
        }
        double lat = espacio.getLatitud();
        double lng = espacio.getLongitud();
        if (!NavegadorMaps.abrirRutaPeatonal(this, lat, lng)) {
            mostrarDialogoSinMaps(lat, lng);
        }
    }

    private void mostrarDialogoSinRed() {
        new MaterialAlertDialogBuilder(this)
                .setIcon(iconoTintado(R.drawable.ic_sin_red))
                .setTitle(R.string.dialogo_sin_red_titulo)
                .setMessage(R.string.dialogo_sin_red_mensaje)
                .setPositiveButton(R.string.dialogo_entendido, null)
                .setNeutralButton(R.string.dialogo_sin_red_ajustes, (d, w) -> abrirAjustesRed())
                .show();
    }

    private void mostrarDialogoSinMaps(double lat, double lng) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialogo_sin_maps_titulo)
                .setMessage(R.string.dialogo_sin_maps_mensaje)
                .setPositiveButton(R.string.dialogo_abrir_navegador, (d, w) -> {
                    if (!NavegadorMaps.abrirRutaEnNavegador(this, lat, lng)) {
                        Toast.makeText(this, R.string.error_sin_navegador, Toast.LENGTH_LONG).show();
                    }
                })
                .setNegativeButton(R.string.dialogo_cancelar, null)
                .show();
    }

    /** Los iconos son blancos; se colorean con el color del tema para el dialogo. */
    @Nullable
    private Drawable iconoTintado(@DrawableRes int recurso) {
        Drawable icono = AppCompatResources.getDrawable(this, recurso);
        if (icono != null) {
            icono = icono.mutate();
            icono.setTint(MaterialColors.getColor(findViewById(R.id.contenido),
                    androidx.appcompat.R.attr.colorPrimary));
        }
        return icono;
    }

    private void abrirAjustesRed() {
        try {
            startActivity(new Intent(Settings.ACTION_WIRELESS_SETTINGS));
        } catch (ActivityNotFoundException e) {
            startActivity(new Intent(Settings.ACTION_SETTINGS));
        }
    }
}
