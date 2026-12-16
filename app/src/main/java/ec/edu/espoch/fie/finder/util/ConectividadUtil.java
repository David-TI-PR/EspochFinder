package ec.edu.espoch.fie.finder.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

import androidx.annotation.NonNull;

/**
 * Deteccion preventiva de conexion (LP-09, RF-02). La consulta del catalogo no
 * la necesita; solo se verifica antes de abrir la ruta en Google Maps.
 */
public final class ConectividadUtil {

    private ConectividadUtil() {
    }

    /** @return {@code true} si hay Wi-Fi, datos moviles o Ethernet con acceso a internet. */
    public static boolean hayConexion(@NonNull Context contexto) {
        ConnectivityManager cm = contexto.getSystemService(ConnectivityManager.class);
        if (cm == null) {
            return false;
        }
        Network red = cm.getActiveNetwork();
        if (red == null) {
            return false;
        }
        NetworkCapabilities capacidades = cm.getNetworkCapabilities(red);
        return capacidades != null
                && capacidades.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                && (capacidades.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
                || capacidades.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
                || capacidades.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET));
    }
}
