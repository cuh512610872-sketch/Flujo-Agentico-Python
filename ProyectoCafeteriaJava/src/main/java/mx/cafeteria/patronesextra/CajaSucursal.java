package mx.cafeteria.patronesextra;
/** Multiton: mantiene una instancia de caja por sucursal identificada. */
public class CajaSucursal {
    private static final java.util.Map<String, CajaSucursal> cajas = new java.util.HashMap<>();
    private final String sucursal;
    private CajaSucursal(String sucursal) { this.sucursal = sucursal; }
    public static synchronized CajaSucursal obtener(String sucursal) {
        if (sucursal == null || sucursal.trim().isEmpty()) throw new IllegalArgumentException("Sucursal requerida");
        return cajas.computeIfAbsent(sucursal, CajaSucursal::new);
    }
    public String getSucursal() { return sucursal; }
}