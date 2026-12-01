package mx.cafeteria.agente;

import mx.cafeteria.singleton.ConfiguracionCafeteria;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;

/**
 * Coordina los casos de uso de la cafetería.
 * Recibe la opción del menú y dirige la solicitud al patrón que corresponde.
 * El caso de uso principal de esta entrega consulta la configuración Singleton.
 */
public class AgenteCasosDeUso {

    /** Identifica la opción recibida y ejecuta el caso de uso correspondiente. */
    public void ejecutar(String opcion) {
        switch (opcion) {
            case "1" -> crearBebida(new FabricaAmericano());
            case "2" -> crearBebida(new FabricaCapuchino());
            case "3" -> crearCombo(new FabricaDesayuno(), "desayuno");
            case "4" -> personalizar();
            case "5" -> copiarProducto();
            case "6" -> consultarConfiguracion();
            default -> System.out.println("Opción no válida.");
        }
    }

    /** Caso de uso Singleton: consulta la única configuración compartida. */
    public String obtenerResumenConfiguracion() {
        ConfiguracionCafeteria configuracion = ConfiguracionCafeteria.getInstancia();
        return "Nombre: " + configuracion.getNombre()
                + " | Impuesto: " + (configuracion.getImpuesto() * 100) + "%"
                + " | Instancia única: confirmada";
    }

    /** Muestra al usuario los datos obtenidos mediante Singleton. */
    private void consultarConfiguracion() {
        System.out.println("Configuración de la cafetería");
        System.out.println(obtenerResumenConfiguracion());
    }

    /** Utiliza una fábrica concreta para crear y mostrar una bebida. */
    private void crearBebida(CreadorBebidas fabrica) {
        Bebida bebida = fabrica.crearBebida();
        bebida.preparar();
        System.out.println(bebida.getNombre() + " - $" + bebida.getPrecio());
    }

    /** Crea una familia de productos para el combo solicitado. */
    private void crearCombo(FabricaCombo fabrica, String nombre) {
        System.out.println("Combo " + nombre + ": "
                + fabrica.crearBebida().descripcion() + " + "
                + fabrica.crearAlimento().descripcion());
    }

    /** Construye una bebida personalizada con opciones de ejemplo. */
    private void personalizar() {
        BebidaPersonalizada bebida = new ConstructorBebida()
                .tipo("Latte").tamano("Grande").leche("Deslactosada")
                .extra("Vainilla").construir();
        System.out.println("Bebida personalizada: " + bebida);
    }

    /** Copia un producto y modifica la copia sin alterar el original. */
    private void copiarProducto() {
        ProductoMenu original = new ProductoMenu("Muffin", 28);
        ProductoMenu copia = (ProductoMenu) original.copiar();
        copia.cambiarNombre("Muffin de chocolate");
        copia.cambiarPrecio(32);
        System.out.println("Original: " + original);
        System.out.println("Copia: " + copia);
    }
}
