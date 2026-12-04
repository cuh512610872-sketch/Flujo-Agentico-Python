package mx.cafeteria.patronesextra;
import java.util.Arrays;
import java.util.List;
/** Lazy Initialization: crea el catálogo solo cuando se solicita por primera vez. */
public class CatalogoProductos {
    private List<String> productos;
    public List<String> obtenerProductos() {
        if (productos == null) productos = Arrays.asList("Café", "Té", "Pan dulce", "Sándwich");
        return productos;
    }
    public boolean estaCargado() { return productos != null; }
}