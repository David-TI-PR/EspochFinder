package ec.edu.espoch.fie.finder.data;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Filtrado por texto, categoria y bloque (LP-06, LP-07). */
public class ConsultaEspaciosTest {

    @Test
    public void sinFiltros_noTieneCondiciones() {
        ConsultaEspacios c = ConsultaEspacios.construir(null, null, null);
        assertNull(c.getSeleccion());
        assertEquals(0, c.getArgumentos().length);
    }

    @Test
    public void textoEnBlanco_seIgnora() {
        assertNull(ConsultaEspacios.construir("   ", null, "").getSeleccion());
    }

    @Test
    public void filtraPorTipoYBloque() {
        ConsultaEspacios c = ConsultaEspacios.construir(null, TipoEspacio.LABORATORIO,
                "Edificio de Ciencias");
        assertEquals("tipo = ? AND bloque_edificio = ?", c.getSeleccion());
        assertArrayEquals(new String[]{"laboratorio", "Edificio de Ciencias"}, c.getArgumentos());
    }

    @Test
    public void texto_buscaEnNombreBloqueYPiso() {
        ConsultaEspacios c = ConsultaEspacios.construir(" cisco ", TipoEspacio.AULA, null);
        assertTrue(c.getSeleccion().startsWith("tipo = ? AND (nombre_oficial LIKE ?"));
        assertArrayEquals(new String[]{"aula", "%cisco%", "%cisco%", "%cisco%"}, c.getArgumentos());
    }

    @Test
    public void texto_escapaComodinesDeLike() {
        // Entrada: 100%_a\b  ->  Salida esperada: 100\%\_a\\b
        assertEquals("100\\%\\_a\\\\b", ConsultaEspacios.escaparLike("100%_a\\b"));
    }
}
