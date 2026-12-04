package mx.cafeteria.patronesextra;
/** Dependency Injection: recibe el servicio que necesita desde fuera. */
public class GestorPedidos {
    private final ServicioNotificaciones notificaciones;
    public GestorPedidos(ServicioNotificaciones notificaciones) { this.notificaciones = notificaciones; }
    public void confirmar(String producto) { notificaciones.enviar("Pedido confirmado: " + producto); }
}