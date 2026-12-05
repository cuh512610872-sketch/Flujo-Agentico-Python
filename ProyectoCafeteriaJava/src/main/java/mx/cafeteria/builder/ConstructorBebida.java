package mx.cafeteria.builder;

/**
 * Builder: permite configurar una bebida personalizada paso a paso.
 * Cada método establece una característica y devuelve el mismo constructor
 * para poder encadenar las llamadas.
 */
public class ConstructorBebida {

    // Estos datos son obligatorios y deben configurarse antes de construir.
    private String tipo;
    private String tamano;
    private String leche;
    // El extra es opcional.
    private String extra = "Sin extra";

    /** Establece el tipo de bebida. */
    public ConstructorBebida tipo(String tipo) {
        this.tipo = tipo;
        return this;
    }

    /** Establece el tamaño de la bebida. */
    public ConstructorBebida tamano(String tamano) {
        this.tamano = tamano;
        return this;
    }

    /** Establece el tipo de leche. */
    public ConstructorBebida leche(String leche) {
        this.leche = leche;
        return this;
    }

    /** Establece un ingrediente extra. */
    public ConstructorBebida extra(String extra) {
        this.extra = extra;
        return this;
    }

    /** Valida los datos obligatorios y crea el producto terminado. */
    public BebidaPersonalizada construir() {
        if (tipo == null || tipo.trim().isEmpty()
                || tamano == null || tamano.trim().isEmpty()
                || leche == null || leche.trim().isEmpty()) {
            throw new IllegalStateException("Tipo, tamaño y leche son obligatorios.");
        }
        return new BebidaPersonalizada(tipo, tamano, leche, extra);
    }
}
