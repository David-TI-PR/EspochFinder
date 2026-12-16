package ec.edu.espoch.fie.finder.ui.lista;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

import ec.edu.espoch.fie.finder.R;
import ec.edu.espoch.fie.finder.data.Espacio;
import ec.edu.espoch.fie.finder.data.EspacioRepository;
import ec.edu.espoch.fie.finder.data.TipoEspacio;
import ec.edu.espoch.fie.finder.ui.detalle.DetalleActivity;
import ec.edu.espoch.fie.finder.util.InsetsUtil;

/**
 * Pantalla de Lista clasificada (LP-04, LP-06, LP-07). Consulta el catalogo
 * SQLite por texto, categoria (aula, laboratorio u otro) y bloque, agrupando los
 * resultados por bloque. Funciona sin conexion a internet.
 */
public class ListaActivity extends AppCompatActivity {

    private static final String EXTRA_TIPO = "ec.edu.espoch.fie.finder.extra.TIPO";
    private static final String ESTADO_BLOQUE = "estado_bloque";
    /** Pausa breve al escribir para no consultar en cada tecla. */
    private static final long RETARDO_BUSQUEDA_MS = 150;

    private EspacioRepository repositorio;
    private EspacioAdapter adapter;

    private TextInputEditText etBuscar;
    private ChipGroup chipsTipo;
    private MaterialAutoCompleteTextView acBloque;
    private TextView tvResultados;
    private RecyclerView rvEspacios;
    private View vistaVacia;

    @Nullable
    private String bloqueSeleccionado;
    /** Descarta respuestas de consultas anteriores que lleguen tarde. */
    private int consultaActual;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable consultaPendiente = this::consultar;

    @NonNull
    public static Intent crearIntent(@NonNull Context contexto, @Nullable TipoEspacio tipo) {
        Intent intent = new Intent(contexto, ListaActivity.class);
        if (tipo != null) {
            intent.putExtra(EXTRA_TIPO, tipo.name());
        }
        return intent;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        repositorio = EspacioRepository.obtener(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        etBuscar = findViewById(R.id.etBuscar);
        chipsTipo = findViewById(R.id.chipsTipo);
        acBloque = findViewById(R.id.acBloque);
        tvResultados = findViewById(R.id.tvResultados);
        rvEspacios = findViewById(R.id.rvEspacios);
        vistaVacia = findViewById(R.id.vistaVacia);
        InsetsUtil.aplicarPadding(rvEspacios, false, true);
        // El margen superior va en la raiz: la barra con filtros se oculta al desplazar.
        InsetsUtil.aplicarPadding(findViewById(R.id.raizLista), true, false);

        adapter = new EspacioAdapter(espacio ->
                startActivity(DetalleActivity.crearIntent(this, espacio.getIdentificador())));
        rvEspacios.setAdapter(adapter);

        if (savedInstanceState == null) {
            seleccionarChipInicial(getIntent().getStringExtra(EXTRA_TIPO));
        } else {
            bloqueSeleccionado = savedInstanceState.getString(ESTADO_BLOQUE);
        }

        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                programarConsulta();
            }
        });
        chipsTipo.setOnCheckedStateChangeListener((group, ids) -> consultar());
        findViewById(R.id.btnLimpiar).setOnClickListener(v -> limpiarFiltros());

        cargarBloques();
        consultar();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(ESTADO_BLOQUE, bloqueSeleccionado);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(consultaPendiente);
        super.onDestroy();
    }

    private void seleccionarChipInicial(@Nullable String tipo) {
        if (TipoEspacio.AULA.name().equals(tipo)) {
            chipsTipo.check(R.id.chipAulas);
        } else if (TipoEspacio.LABORATORIO.name().equals(tipo)) {
            chipsTipo.check(R.id.chipLaboratorios);
        } else if (TipoEspacio.OTRO.name().equals(tipo)) {
            chipsTipo.check(R.id.chipOtros);
        } else {
            chipsTipo.check(R.id.chipTodos);
        }
    }

    private void cargarBloques() {
        repositorio.obtenerBloques(bloques -> {
            if (isDestroyed()) return;
            List<String> opciones = new ArrayList<>(bloques.size() + 1);
            opciones.add(getString(R.string.lista_todos_bloques));
            opciones.addAll(bloques);
            acBloque.setAdapter(new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, opciones));
            acBloque.setText(bloqueSeleccionado != null ? bloqueSeleccionado : opciones.get(0), false);
            acBloque.setOnItemClickListener((parent, view, posicion, id) -> {
                bloqueSeleccionado = posicion == 0 ? null : opciones.get(posicion);
                consultar();
            });
        });
    }

    @Nullable
    private TipoEspacio tipoSeleccionado() {
        int id = chipsTipo.getCheckedChipId();
        if (id == R.id.chipAulas) return TipoEspacio.AULA;
        if (id == R.id.chipLaboratorios) return TipoEspacio.LABORATORIO;
        if (id == R.id.chipOtros) return TipoEspacio.OTRO;
        return null;
    }

    private void programarConsulta() {
        handler.removeCallbacks(consultaPendiente);
        handler.postDelayed(consultaPendiente, RETARDO_BUSQUEDA_MS);
    }

    private void consultar() {
        handler.removeCallbacks(consultaPendiente);
        final int numero = ++consultaActual;
        String texto = etBuscar.getText() == null ? "" : etBuscar.getText().toString();
        repositorio.buscar(texto, tipoSeleccionado(), bloqueSeleccionado, espacios -> {
            if (isDestroyed() || numero != consultaActual) return;
            mostrar(espacios);
        });
    }

    private void mostrar(@NonNull List<Espacio> espacios) {
        boolean vacio = espacios.isEmpty();
        adapter.mostrar(espacios, () -> {
            if (!vacio) {
                rvEspacios.scrollToPosition(0);
            }
        });
        vistaVacia.setVisibility(vacio ? View.VISIBLE : View.GONE);
        rvEspacios.setVisibility(vacio ? View.INVISIBLE : View.VISIBLE);
        tvResultados.setText(getResources().getQuantityString(
                R.plurals.lista_resultados, espacios.size(), espacios.size()));
    }

    private void limpiarFiltros() {
        bloqueSeleccionado = null;
        acBloque.setText(getString(R.string.lista_todos_bloques), false);
        etBuscar.setText(null);
        chipsTipo.check(R.id.chipTodos);
        consultar();
    }
}
