package mx.cafeteria.builder;

/**
 * Builder: permite construir una bebida personalizada
 * configurando sus características paso a paso.
 */
public class ConstructorBebida {

    // Valores predeterminados de la bebida.
    private String tipo = "Latte";
    private String tamano = "Mediano";
    private String leche = "Entera";
    private String extra = "Sin extra";

    /**
     * Establece el tipo de bebida.
     */
    public ConstructorBebida tipo(String tipo) {
        this.tipo = tipo;
        return this;
    }

    /**
     * Establece el tamaño de la bebida.
     */
    public ConstructorBebida tamano(String tamano) {
        this.tamano = tamano;
        return this;
    }

    /**
     * Establece el tipo de leche.
     */
    public ConstructorBebida leche(String leche) {
        this.leche = leche;
        return this;
    }

    /**
     * Establece un ingrediente extra.
     */
    public ConstructorBebida extra(String extra) {
        this.extra = extra;
        return this;
    }

    /**
     * Construye y devuelve la bebida personalizada.
     */
    public BebidaPersonalizada construir() {
        return new BebidaPersonalizada(tipo, tamano, leche, extra);
    }
}
