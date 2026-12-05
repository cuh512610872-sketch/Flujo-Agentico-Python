package mx.cafeteria.patronesextra;
import java.util.ArrayList;
import java.util.List;
/** Object Pool: reutiliza pases en lugar de crear uno cada vez. */
public class PiscinaPases {
    private final List<PasePedido> pases = new ArrayList<>();
    public PiscinaPases(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad de pases no puede ser negativa.");
        }
        for (int i = 0; i < cantidad; i++) {
            pases.add(new PasePedido());
        }
    }
    public PasePedido obtener(int numero) {
        for (PasePedido pase : pases) if (!pase.estaOcupado()) { pase.asignar(numero); return pase; }
        return null;
    }
    public void liberar(PasePedido pase) { if (pase != null && pases.contains(pase)) pase.liberar(); }
}