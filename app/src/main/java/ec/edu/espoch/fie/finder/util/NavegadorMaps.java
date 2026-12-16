package ec.edu.espoch.fie.finder.util;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import androidx.annotation.NonNull;

import java.util.Locale;

/**
 * Enrutador hacia Google Maps mediante Intent explicito en modo peatonal
 * (LP-08, RF-01, Anexo C.3). No usa SDK de mapas ni servidores propios.
 */
public final class NavegadorMaps {

    /** Paquete de la aplicacion Google Maps (declarado en {@code <queries>} del manifiesto). */
    public static final String PAQUETE_MAPS = "com.google.android.apps.maps";

    private NavegadorMaps() {
    }

    /** URI de navegacion de Google Maps con destino y modo a pie ({@code mode=w}). */
    @NonNull
    public static String uriNavegacionPeatonal(double latitud, double longitud) {
        return "google.navigation:q=" + formatear(latitud) + "," + formatear(longitud) + "&mode=w";
    }

    /** URL web equivalente, usada solo si Google Maps no esta instalado. */
    @NonNull
    public static String urlWebPeatonal(double latitud, double longitud) {
        return "https://www.google.com/maps/dir/?api=1&destination="
                + formatear(latitud) + "," + formatear(longitud) + "&travelmode=walking";
    }

    /**
     * Abre la ruta peatonal en la app Google Maps.
     *
     * @return {@code false} si Google Maps no esta instalado o deshabilitado.
     */
    public static boolean abrirRutaPeatonal(@NonNull Context contexto, double latitud, double longitud) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uriNavegacionPeatonal(latitud, longitud)));
        intent.setPackage(PAQUETE_MAPS);
        try {
            contexto.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    /**
     * Abre la ruta en el navegador web como alternativa.
     *
     * @return {@code false} si no hay ninguna aplicacion capaz de abrir la URL.
     */
    public static boolean abrirRutaEnNavegador(@NonNull Context contexto, double latitud, double longitud) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(urlWebPeatonal(latitud, longitud)));
        try {
            contexto.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    /** Coordenada decimal con punto y 7 decimales (precision aprox. de 1 cm). */
    @NonNull
    static String formatear(double coordenada) {
        return String.format(Locale.US, "%.7f", coordenada);
    }
}
