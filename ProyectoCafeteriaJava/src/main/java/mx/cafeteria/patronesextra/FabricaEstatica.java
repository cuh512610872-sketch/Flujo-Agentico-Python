package mx.cafeteria.patronesextra;
/** Static Factory Method: ofrece métodos estáticos para crear productos. */
public class FabricaEstatica {
    public static String crearCafeDelDia() { return "Café del día - $30"; }
    public static String crearTeDelDia() { return "Té del día - $25"; }
    private FabricaEstatica() {}
}