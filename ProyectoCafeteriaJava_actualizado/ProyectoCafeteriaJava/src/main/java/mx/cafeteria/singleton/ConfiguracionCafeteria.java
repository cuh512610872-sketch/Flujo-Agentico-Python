package mx.cafeteria.singleton;

/**
 * Implementa Singleton para compartir una sola configuración de la cafetería.
 * El constructor privado evita que otras clases creen instancias directamente.
 */
public class ConfiguracionCafeteria {

    // Guarda la única instancia que utilizará toda la aplicación.
    private static ConfiguracionCafeteria instancia;

    // Datos generales que se consultan desde los casos de uso.
    private final String nombre = "Cafetería Java";
    private final double impuesto = 0.16;

    /** Constructor privado: impide crear objetos con la palabra new. */
    private ConfiguracionCafeteria() {
    }

    /**
     * Devuelve siempre la misma instancia.
     * Si todavía no existe, la crea la primera vez que se solicita.
     */
    public static ConfiguracionCafeteria getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionCafeteria();
        }
        return instancia;
    }

    /** Devuelve el nombre configurado para la cafetería. */
    public String getNombre() {
        return nombre;
    }

    /** Devuelve el impuesto expresado como decimal (0.16 equivale al 16 %). */
    public double getImpuesto() {
        return impuesto;
    }
}
