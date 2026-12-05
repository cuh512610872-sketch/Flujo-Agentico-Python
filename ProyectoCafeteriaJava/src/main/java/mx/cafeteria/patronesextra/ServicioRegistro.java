package mx.cafeteria.patronesextra;

/** Servicio alternativo que conserva el último mensaje recibido. */
public class ServicioRegistro implements ServicioNotificaciones {
    private String ultimoMensaje;

    @Override
    public void enviar(String mensaje) {
        ultimoMensaje = mensaje;
    }

    public String getUltimoMensaje() {
        return ultimoMensaje;
    }
}
