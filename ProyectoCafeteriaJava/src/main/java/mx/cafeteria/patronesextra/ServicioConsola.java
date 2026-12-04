package mx.cafeteria.patronesextra;
public class ServicioConsola implements ServicioNotificaciones {
    public void enviar(String mensaje) { System.out.println("NOTIFICACIÓN: " + mensaje); }
}