package mx.cafeteria;

import mx.cafeteria.singleton.ConfiguracionCafeteria;
import mx.cafeteria.agente.AgenteCasosDeUso;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;

/** Pruebas manuales automatizadas mediante condiciones sencillas. */
public class PruebasProyecto {

    /** Ejecuta las pruebas de Factory Method y de los patrones conservados. */
    public static void main(String[] args) {
        // Factory Method: cada fábrica debe producir el tipo de bebida esperado.
        comprobar(new FabricaAmericano().crearBebida() instanceof CafeAmericano,
                "Factory Method: fábrica de americano");
        comprobar(new FabricaCapuchino().crearBebida() instanceof Capuchino,
                "Factory Method: fábrica de capuchino");
        comprobar(new FabricaChocolate().crearBebida() instanceof ChocolateCaliente,
                "Factory Method: fábrica de chocolate");

        // El agente coordina la selección de fábrica a partir de la opción del menú.
        AgenteCasosDeUso agente = new AgenteCasosDeUso();
        comprobar(agente.crearBebidaSegunOpcion("1").getNombre().equals("Café americano"),
                "Agente: selección de café americano");
        comprobar(agente.crearBebidaSegunOpcion("2").getNombre().equals("Capuchino"),
                "Agente: selección de capuchino");
        comprobar(agente.crearBebidaSegunOpcion("3").getNombre().equals("Chocolate caliente"),
                "Agente: selección de chocolate");
        comprobar(agente.crearBebidaSegunOpcion("9") == null,
                "Agente: rechazo de opción de bebida no válida");

        // Singleton se conserva como funcionalidad complementaria.
        ConfiguracionCafeteria primera = ConfiguracionCafeteria.getInstancia();
        ConfiguracionCafeteria segunda = ConfiguracionCafeteria.getInstancia();
        comprobar(primera == segunda, "Singleton: una sola instancia");
        comprobar(agente.obtenerResumenConfiguracion().contains("16.0%"),
                "Singleton: consulta desde el agente");

        // Se comprueban también los otros patrones que ya formaban parte del proyecto.
        FabricaCombo fabrica = new FabricaDesayuno();
        comprobar(fabrica.crearAlimento().descripcion().equals("Sándwich de jamón"),
                "Abstract Factory");
        BebidaPersonalizada bebida = new ConstructorBebida()
                .tipo("Latte")
                .tamano("Grande")
                .leche("Avena")
                .extra("Vainilla")
                .construir();
        comprobar(bebida.toString().contains("Latte")
                && bebida.toString().contains("Grande")
                && bebida.toString().contains("Avena")
                && bebida.toString().contains("Vainilla"),
                "Builder: construye una bebida con sus cuatro características");
        ProductoMenu producto = new ProductoMenu("Muffin", 28);
        ProductoMenu copia = (ProductoMenu) producto.copiar();
        copia.cambiarNombre("Muffin especial");
        comprobar(!producto.getNombre().equals(copia.getNombre()), "Prototype");

        System.out.println("Todas las pruebas finalizaron correctamente.");
    }

    /** Muestra el resultado y detiene las pruebas cuando una condición falla. */
    private static void comprobar(boolean correcto, String nombrePrueba) {
        if (!correcto) {
            throw new AssertionError("Falló: " + nombrePrueba);
        }
        System.out.println("[OK] " + nombrePrueba);
    }
}
