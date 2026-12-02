package mx.cafeteria;

import mx.cafeteria.singleton.*;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;

/**
 * Pruebas básicas para comprobar el funcionamiento
 * de los cinco patrones creacionales del proyecto.
 */
public class PruebasProyecto {

    public static void main(String[] args) {

        // Prueba Singleton: comprueba que exista una sola instancia.
        comprobar(
            ConfiguracionCafeteria.getInstancia() == ConfiguracionCafeteria.getInstancia(),
            "Singleton"
        );

        // Prueba Factory Method: comprueba la creación de un capuchino.
        comprobar(
            new FabricaCapuchino().crearBebida().getNombre().equals("Capuchino"),
            "Factory Method"
        );

        // Prueba Abstract Factory: comprueba un producto del combo desayuno.
        FabricaCombo fabrica = new FabricaDesayuno();

        comprobar(
            fabrica.crearAlimento().descripcion().equals("Sándwich de jamón"),
            "Abstract Factory"
        );

        // Prueba Builder: construye una bebida personalizada paso a paso.
        BebidaPersonalizada bebida = new ConstructorBebida()
            .tipo("Latte")
            .tamano("Grande")
            .leche("Avena")
            .extra("Vainilla")
            .construir();

        // Comprueba que la bebida conserve las características elegidas.
        comprobar(
            bebida.toString().contains("Latte")
                && bebida.toString().contains("Grande")
                && bebida.toString().contains("Avena")
                && bebida.toString().contains("Vainilla"),
            "Builder"
        );

        // Prueba Prototype: comprueba que la copia pueda modificarse
        // sin cambiar el producto original.
        ProductoMenu original = new ProductoMenu("Muffin", 28);
        ProductoMenu copia = (ProductoMenu) original.copiar();

        copia.cambiarNombre("Muffin especial");

        comprobar(
            !original.getNombre().equals(copia.getNombre()),
            "Prototype"
        );

        System.out.println("Todas las pruebas finalizaron correctamente.");
    }

    /**
     * Muestra el resultado de cada prueba.
     * Si una prueba falla, detiene el programa con un error.
     */
    private static void comprobar(boolean correcto, String nombre) {

        if (!correcto) {
            throw new AssertionError("Falló: " + nombre);
        }

        System.out.println("[OK] " + nombre);
    }
}
