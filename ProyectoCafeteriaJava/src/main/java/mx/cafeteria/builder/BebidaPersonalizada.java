package mx.cafeteria.builder;

/**
 * Producto terminado del patrón Builder.
 * Guarda las características de una bebida personalizada.
 */
public class BebidaPersonalizada {

    // Características que tendrá la bebida creada.
    private final String tipo;
    private final String tamano;
    private final String leche;
    private final String extra;

    /** Recibe los datos configurados por ConstructorBebida. */
    BebidaPersonalizada(String tipo, String tamano, String leche, String extra) {
        this.tipo = tipo;
        this.tamano = tamano;
        this.leche = leche;
        this.extra = extra;
    }

    /** Devuelve las características de la bebida en un solo texto. */
    @Override
    public String toString() {
        return "Tipo: " + tipo
                + " | Tamaño: " + tamano
                + " | Leche: " + leche
                + " | Extra: " + extra;
    }
}
