package mx.cafeteria.patronesextra;
/** Service Locator: registra y localiza servicios compartidos de la aplicación. */
public class LocalizadorServicios {
    private static ServicioNotificaciones notificaciones;
    public static void registrarNotificaciones(ServicioNotificaciones servicio) { notificaciones = servicio; }
    public static ServicioNotificaciones obtenerNotificaciones() {
        if (notificaciones == null) throw new IllegalStateException("Servicio de notificaciones no registrado");
        return notificaciones;
    }
    private LocalizadorServicios() {}
}