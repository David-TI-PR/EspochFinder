package ec.edu.espoch.fie.finder.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Locale;

/** Verifica la URI del Intent peatonal enviada a Google Maps (LP-08, PF-09/PF-10). */
public class NavegadorMapsTest {

    @Test
    public void uriNavegacion_usaModoPeatonal() {
        String uri = NavegadorMaps.uriNavegacionPeatonal(-1.655867, -78.674896);
        assertEquals("google.navigation:q=-1.6558670,-78.6748960&mode=w", uri);
    }

    @Test
    public void uriNavegacion_usaPuntoDecimalAunqueElIdiomaUseComa() {
        Locale original = Locale.getDefault();
        try {
            Locale.setDefault(new Locale("es", "EC"));
            String uri = NavegadorMaps.uriNavegacionPeatonal(-1.5, -78.25);
            assertEquals("google.navigation:q=-1.5000000,-78.2500000&mode=w", uri);
        } finally {
            Locale.setDefault(original);
        }
    }

    @Test
    public void urlWeb_usaRutaAPie() {
        String url = NavegadorMaps.urlWebPeatonal(-1.655867, -78.674896);
        assertTrue(url.startsWith("https://www.google.com/maps/dir/?api=1"));
        assertTrue(url.contains("destination=-1.6558670,-78.6748960"));
        assertTrue(url.endsWith("travelmode=walking"));
    }
}
