package mx.cafeteria.builder;

/**
 * Builder: permite configurar una bebida personalizada paso a paso.
 * Cada método establece una característica y devuelve el mismo constructor
 * para poder encadenar las llamadas.
 */
public class ConstructorBebida {

    // Valores predeterminados si el usuario no cambia alguna característica.
    private String tipo = "Latte";
    private String tamano = "Mediano";
    private String leche = "Entera";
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

    /** Finaliza la configuración y crea el producto terminado. */
    public BebidaPersonalizada construir() {
        return new BebidaPersonalizada(tipo, tamano, leche, extra);
    }
}
