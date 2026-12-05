package mx.cafeteria.patronesextra;

import java.util.HashMap;
import java.util.Map;

/** Service Locator: registra y localiza servicios compartidos mediante una clave. */
public class LocalizadorServicios {
    private static final Map<String, ServicioNotificaciones> servicios = new HashMap<>();

    /** Registra un servicio con la clave indicada. */
    public static void registrar(String clave, ServicioNotificaciones servicio) {
        if (clave == null || clave.trim().isEmpty()) {
            throw new IllegalArgumentException("La clave del servicio es obligatoria.");
        }
        if (servicio == null) {
            throw new IllegalArgumentException("El servicio no puede ser nulo.");
        }
        servicios.put(clave, servicio);
    }

    /** Recupera el servicio asociado a una clave. */
    public static ServicioNotificaciones obtener(String clave) {
        if (clave == null || clave.trim().isEmpty()) {
            throw new IllegalArgumentException("La clave del servicio es obligatoria.");
        }
        ServicioNotificaciones servicio = servicios.get(clave);
        if (servicio == null) {
            throw new IllegalStateException("No existe un servicio registrado con la clave: " + clave);
        }
        return servicio;
    }

    private LocalizadorServicios() {}
}
