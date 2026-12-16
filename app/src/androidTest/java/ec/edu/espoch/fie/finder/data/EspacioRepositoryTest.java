package ec.edu.espoch.fie.finder.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.os.SystemClock;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

/**
 * Pruebas sobre la base SQLite real precargada en el APK (LP-05, LP-06).
 * Respaldan el caso PF-07: consulta offline con respuesta menor o igual a 1,0 s.
 */
@RunWith(AndroidJUnit4.class)
public class EspacioRepositoryTest {

    private static final int TOTAL_ESPACIOS = 93;

    private EspacioRepository repo;

    @Before
    public void setUp() {
        Context ctx = ApplicationProvider.getApplicationContext();
        repo = EspacioRepository.obtener(ctx);
    }

    @Test
    public void catalogoCompletoPrecargado() {
        assertEquals(TOTAL_ESPACIOS, repo.contarSync(null));
        assertEquals(50, repo.contarSync(TipoEspacio.AULA));
        assertEquals(35, repo.contarSync(TipoEspacio.LABORATORIO));
        assertEquals(8, repo.contarSync(TipoEspacio.OTRO));
    }

    @Test
    public void filtraPorTipoYBloque() {
        List<Espacio> labs = repo.buscarSync(null, TipoEspacio.LABORATORIO, "Edificio de Ciencias");
        assertFalse(labs.isEmpty());
        for (Espacio e : labs) {
            assertEquals(TipoEspacio.LABORATORIO, e.getTipo());
            assertEquals("Edificio de Ciencias", e.getBloqueEdificio());
        }
    }

    @Test
    public void textoSinCoincidencias_devuelveListaVacia() {
        assertTrue(repo.buscarSync("zzz-no-existe", null, null).isEmpty());
    }

    @Test
    public void bloquesOrdenadosYSinDuplicados() {
        List<String> bloques = repo.obtenerBloquesSync();
        assertEquals(8, bloques.size());
        for (int i = 1; i < bloques.size(); i++) {
            assertTrue(bloques.get(i - 1).compareToIgnoreCase(bloques.get(i)) < 0);
        }
    }

    @Test
    public void obtenerPorId_devuelveCoordenadasValidas() {
        Espacio e = repo.obtenerPorIdSync(1);
        assertNotNull(e);
        assertTrue(e.tieneCoordenadas());
        assertEquals(-1.655867, e.getLatitud(), 1e-6);
    }

    @Test
    public void todosLosEspaciosTienenCoordenadas() {
        for (Espacio e : repo.buscarSync(null, null, null)) {
            assertTrue(e.getNombreOficial(), e.tieneCoordenadas());
        }
    }

    @Test
    public void espaciosFie_usanLaCoordenadaDelEdificioPrincipal() {
        List<Espacio> fie = repo.buscarSync(null, null,
                "Facultad de Informática y Electrónica (FIE)");
        assertEquals(17, fie.size());
        for (Espacio e : fie) {
            assertEquals(-1.6563024, e.getLatitud(), 1e-7);
            assertEquals(-78.6757830, e.getLongitud(), 1e-7);
        }
    }

    @Test
    public void soloLosEspaciosDeTipoOtroTienenCategoriaYFuncion() {
        for (Espacio e : repo.buscarSync(null, null, null)) {
            boolean esOtro = e.getTipo() == TipoEspacio.OTRO;
            assertEquals(e.getNombreOficial(), esOtro, e.getCategoria() != null);
            assertEquals(e.getNombreOficial(), esOtro, e.getFuncion() != null);
        }
    }

    @Test
    public void consultaCompleta_respondeEnMenosDeUnSegundo() {
        repo.contarSync(null); // abre la base
        long inicio = SystemClock.elapsedRealtime();
        repo.buscarSync("lab", null, null);
        long duracion = SystemClock.elapsedRealtime() - inicio;
        assertTrue("La consulta tardo " + duracion + " ms", duracion <= 1000);
    }
}
