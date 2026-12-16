package ec.edu.espoch.fie.finder.data;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Crea la base SQLite local a partir del script precargado en
 * {@code assets/db/espacios_fie.sql} (LP-05). La base es de solo lectura para el
 * usuario: cuando el catalogo cambia (riesgo R-04) se sube {@link #VERSION_BD}
 * y se genera un nuevo APK, lo que recrea la tabla con los datos actualizados.
 */
public final class EspacioDbHelper extends SQLiteOpenHelper {

    private static final String NOMBRE_BD = "espoch_finder.db";
    /** Incrementar cada vez que se modifique el script de datos. */
    static final int VERSION_BD = 3;
    private static final String SCRIPT = "db/espacios_fie.sql";

    // Guarda solo el contexto de la aplicacion (ver obtener()), que vive tanto como el proceso.
    @SuppressLint("StaticFieldLeak")
    private static volatile EspacioDbHelper instancia;

    private final Context contexto;

    private EspacioDbHelper(@NonNull Context contexto) {
        super(contexto, NOMBRE_BD, null, VERSION_BD);
        this.contexto = contexto;
    }

    @NonNull
    public static EspacioDbHelper obtener(@NonNull Context contexto) {
        if (instancia == null) {
            synchronized (EspacioDbHelper.class) {
                if (instancia == null) {
                    instancia = new EspacioDbHelper(contexto.getApplicationContext());
                }
            }
        }
        return instancia;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.beginTransaction();
        try {
            ejecutarScript(db);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
        // El catalogo no contiene datos del usuario: se reemplaza completo.
        db.execSQL("DROP TABLE IF EXISTS " + EspacioContrato.TABLA);
        onCreate(db);
    }

    @Override
    public void onDowngrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
        onUpgrade(db, versionAnterior, versionNueva);
    }

    /**
     * Ejecuta el script linea por linea. Ignora comentarios {@code --} y une las
     * lineas hasta encontrar el ';' final de cada sentencia.
     */
    private void ejecutarScript(SQLiteDatabase db) {
        try (InputStream in = contexto.getAssets().open(SCRIPT);
             BufferedReader lector = new BufferedReader(
                     new InputStreamReader(in, StandardCharsets.UTF_8))) {
            StringBuilder sentencia = new StringBuilder();
            String linea;
            while ((linea = lector.readLine()) != null) {
                String limpia = quitarComentario(linea).trim();
                if (limpia.isEmpty()) {
                    continue;
                }
                sentencia.append(limpia).append(' ');
                if (limpia.endsWith(";")) {
                    db.execSQL(sentencia.toString());
                    sentencia.setLength(0);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer el catalogo precargado " + SCRIPT, e);
        }
    }

    /** Elimina un comentario {@code --} que no este dentro de una cadena SQL. */
    static String quitarComentario(String linea) {
        boolean enCadena = false;
        for (int i = 0; i < linea.length(); i++) {
            char c = linea.charAt(i);
            if (c == '\'') {
                enCadena = !enCadena;
            } else if (!enCadena && c == '-' && i + 1 < linea.length() && linea.charAt(i + 1) == '-') {
                return linea.substring(0, i);
            }
        }
        return linea;
    }
}
