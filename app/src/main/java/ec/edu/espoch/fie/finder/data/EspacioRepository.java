package ec.edu.espoch.fie.finder.data;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Punto unico de acceso al catalogo local de espacios. Las consultas se ejecutan
 * en un hilo de fondo y el resultado se entrega en el hilo principal, de modo que
 * la interfaz nunca se bloquea (RNF-01: respuesta {@literal <=} 1,0 s).
 */
public final class EspacioRepository {

    /** Recibe el resultado de una consulta en el hilo principal. */
    public interface Callback<T> {
        void onResultado(T resultado);
    }

    private static final String[] COLUMNAS = {
            EspacioContrato.COL_ID, EspacioContrato.COL_TIPO, EspacioContrato.COL_NOMBRE,
            EspacioContrato.COL_BLOQUE, EspacioContrato.COL_PISO,
            EspacioContrato.COL_LATITUD, EspacioContrato.COL_LONGITUD,
            EspacioContrato.COL_CAPACIDAD, EspacioContrato.COL_PROYECTOR,
            EspacioContrato.COL_CATEGORIA, EspacioContrato.COL_FUNCION
    };

    private static final ExecutorService EJECUTOR = Executors.newSingleThreadExecutor();
    private static volatile EspacioRepository instancia;

    private final EspacioDbHelper helper;
    private final Handler hiloPrincipal = new Handler(Looper.getMainLooper());

    private EspacioRepository(@NonNull Context contexto) {
        this.helper = EspacioDbHelper.obtener(contexto);
    }

    @NonNull
    public static EspacioRepository obtener(@NonNull Context contexto) {
        if (instancia == null) {
            synchronized (EspacioRepository.class) {
                if (instancia == null) {
                    instancia = new EspacioRepository(contexto);
                }
            }
        }
        return instancia;
    }

    // ---------------------------------------------------------------- API asincrona

    public void buscar(@Nullable String texto, @Nullable TipoEspacio tipo, @Nullable String bloque,
                       @NonNull Callback<List<Espacio>> callback) {
        ejecutar(() -> buscarSync(texto, tipo, bloque), callback);
    }

    public void obtenerBloques(@NonNull Callback<List<String>> callback) {
        ejecutar(this::obtenerBloquesSync, callback);
    }

    public void obtenerPorId(long identificador, @NonNull Callback<Espacio> callback) {
        ejecutar(() -> obtenerPorIdSync(identificador), callback);
    }

    public void contar(@Nullable TipoEspacio tipo, @NonNull Callback<Integer> callback) {
        ejecutar(() -> contarSync(tipo), callback);
    }

    // ---------------------------------------------------------------- API sincrona

    @WorkerThread
    @NonNull
    public List<Espacio> buscarSync(@Nullable String texto, @Nullable TipoEspacio tipo,
                                    @Nullable String bloque) {
        ConsultaEspacios consulta = ConsultaEspacios.construir(texto, tipo, bloque);
        List<Espacio> resultado = new ArrayList<>();
        try (Cursor c = bd().query(EspacioContrato.TABLA, COLUMNAS, consulta.getSeleccion(),
                consulta.getArgumentos(), null, null, EspacioContrato.ORDEN_CATALOGO)) {
            while (c.moveToNext()) {
                Espacio espacio = leer(c);
                if (espacio != null) {
                    resultado.add(espacio);
                }
            }
        }
        return resultado;
    }

    @WorkerThread
    @NonNull
    public List<String> obtenerBloquesSync() {
        List<String> bloques = new ArrayList<>();
        try (Cursor c = bd().query(true, EspacioContrato.TABLA,
                new String[]{EspacioContrato.COL_BLOQUE}, null, null, null, null,
                EspacioContrato.COL_BLOQUE + " COLLATE NOCASE", null)) {
            while (c.moveToNext()) {
                bloques.add(c.getString(0));
            }
        }
        return bloques;
    }

    @WorkerThread
    @Nullable
    public Espacio obtenerPorIdSync(long identificador) {
        try (Cursor c = bd().query(EspacioContrato.TABLA, COLUMNAS,
                EspacioContrato.COL_ID + " = ?", new String[]{String.valueOf(identificador)},
                null, null, null)) {
            return c.moveToFirst() ? leer(c) : null;
        }
    }

    @WorkerThread
    public int contarSync(@Nullable TipoEspacio tipo) {
        String seleccion = tipo == null ? null : EspacioContrato.COL_TIPO + " = ?";
        String[] args = tipo == null ? null : new String[]{tipo.getValorBd()};
        try (Cursor c = bd().query(EspacioContrato.TABLA, new String[]{"COUNT(*)"},
                seleccion, args, null, null, null)) {
            return c.moveToFirst() ? c.getInt(0) : 0;
        }
    }

    // ---------------------------------------------------------------- internos

    private SQLiteDatabase bd() {
        return helper.getReadableDatabase();
    }

    private <T> void ejecutar(@NonNull java.util.concurrent.Callable<T> tarea,
                              @NonNull Callback<T> callback) {
        EJECUTOR.execute(() -> {
            T resultado;
            try {
                resultado = tarea.call();
            } catch (Exception e) {
                throw new IllegalStateException("Error al consultar el catalogo local", e);
            }
            hiloPrincipal.post(() -> callback.onResultado(resultado));
        });
    }

    @Nullable
    private static Espacio leer(@NonNull Cursor c) {
        TipoEspacio tipo = TipoEspacio.desdeValorBd(c.getString(1));
        if (tipo == null) {
            return null;
        }
        Double latitud = c.isNull(5) ? null : c.getDouble(5);
        Double longitud = c.isNull(6) ? null : c.getDouble(6);
        return new Espacio(
                c.getLong(0), tipo, c.getString(2), c.getString(3), c.getString(4),
                latitud, longitud, c.getInt(7), c.getInt(8) == 1,
                c.getString(9), c.getString(10));
    }
}
