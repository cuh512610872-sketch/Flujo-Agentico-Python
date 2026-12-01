package mx.cafeteria;

import mx.cafeteria.singleton.*;
import mx.cafeteria.agente.AgenteCasosDeUso;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;

/** Pruebas sencillas para comprobar Singleton y los demás patrones conservados. */
public class PruebasProyecto {

    /** Ejecuta todas las comprobaciones y muestra el resultado en consola. */
    public static void main(String[] args) {
        ConfiguracionCafeteria primera = ConfiguracionCafeteria.getInstancia();
        ConfiguracionCafeteria segunda = ConfiguracionCafeteria.getInstancia();
        comprobar(primera == segunda, "Singleton: una sola instancia");
        comprobar(primera.getNombre().equals("Cafetería Java"), "Singleton: nombre de cafetería");
        comprobar(primera.getImpuesto() == 0.16, "Singleton: impuesto del 16%");

        // Comprueba que el agente realmente ejecuta el caso de uso Singleton.
        AgenteCasosDeUso agente = new AgenteCasosDeUso();
        String resumen = agente.obtenerResumenConfiguracion();
        comprobar(resumen.contains("Cafetería Java") && resumen.contains("16.0%"),
                "Agente: consulta de configuración Singleton");

        comprobar(new FabricaCapuchino().crearBebida().getNombre().equals("Capuchino"),
                "Factory Method");
        FabricaCombo fabrica = new FabricaDesayuno();
        comprobar(fabrica.crearAlimento().descripcion().equals("Sándwich de jamón"),
                "Abstract Factory");
        BebidaPersonalizada bebida = new ConstructorBebida()
                .tamano("Grande").leche("Avena").construir();
        comprobar(bebida.toString().contains("Avena"), "Builder");
        ProductoMenu producto = new ProductoMenu("Muffin", 28);
        ProductoMenu copia = (ProductoMenu) producto.copiar();
        copia.cambiarNombre("Muffin especial");
        comprobar(!producto.getNombre().equals(copia.getNombre()), "Prototype");

        System.out.println("Todas las pruebas finalizaron correctamente.");
    }

    /** Detiene la ejecución si una condición no se cumple. */
    private static void comprobar(boolean correcto, String nombrePrueba) {
        if (!correcto) {
            throw new AssertionError("Falló: " + nombrePrueba);
        }
        System.out.println("[OK] " + nombrePrueba);
    }
}
