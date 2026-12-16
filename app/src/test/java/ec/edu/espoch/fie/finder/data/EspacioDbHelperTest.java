package ec.edu.espoch.fie.finder.data;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Lectura del script SQL precargado. */
public class EspacioDbHelperTest {

    @Test
    public void quitaComentarioAlFinal() {
        assertEquals("INSERT INTO t VALUES (1);  ",
                EspacioDbHelper.quitarComentario("INSERT INTO t VALUES (1);  -- TODO RT-01"));
    }

    @Test
    public void respetaGuionesDentroDeCadenas() {
        String linea = "INSERT INTO t VALUES ('Aula -- 1', 'GICI- ETEL');";
        assertEquals(linea, EspacioDbHelper.quitarComentario(linea));
    }

    @Test
    public void lineaSoloComentario_quedaVacia() {
        assertEquals("", EspacioDbHelper.quitarComentario("-- Edificio de Ciencias"));
    }
}
