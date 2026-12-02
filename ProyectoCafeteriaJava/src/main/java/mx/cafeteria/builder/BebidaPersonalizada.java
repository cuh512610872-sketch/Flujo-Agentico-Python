package mx.cafeteria.builder;

/**
 * Representa el producto final creado mediante el patrón Builder.
 * Guarda las características de una bebida personalizada.
 */
public class BebidaPersonalizada {

    // Características de la bebida.
    private final String tipo;
    private final String tamano;
    private final String leche;
    private final String extra;

    /**
     * Constructor que recibe las características de la bebida.
     */
    BebidaPersonalizada(String tipo, String tamano, String leche, String extra) {
        this.tipo = tipo;
        this.tamano = tamano;
        this.leche = leche;
        this.extra = extra;
    }

    /**
     * Muestra la información completa de la bebida personalizada.
     */
    @Override
    public String toString() {
        return "Tipo: " + tipo
                + " | Tamaño: " + tamano
                + " | Leche: " + leche
                + " | Extra: " + extra;
    }
}
