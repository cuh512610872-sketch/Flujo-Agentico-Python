
package mx.cafeteria.agente;

import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;

/** Coordina los casos de uso de la cafetería. */
public class AgenteCasosDeUso {

    public void ejecutar(String opcion) {

        switch(opcion) {
            case "1":
                crearBebida(new FabricaAmericano());
                break;

            case "2":
                crearBebida(new FabricaCapuchino());
                break;

            case "3":
                crearBebida(new FabricaChocolate());
                break;

            case "4":
                crearCombo(new FabricaDesayuno(), "desayuno");
                break;

            case "5":
                crearCombo(new FabricaMerienda(), "merienda");
                break;

            case "6":
                personalizar();
                break;

            case "7":
                copiarProducto();
                break;

            default:
                System.out.println("Opción no válida.");
                break;
        }
    }

    // Crea una bebida utilizando Factory Method.
    private void crearBebida(CreadorBebidas fabrica) {

        Bebida b = fabrica.crearBebida();

        b.preparar();

        System.out.println(b.getNombre() + " - $" + b.getPrecio());
    }

    // Crea un combo utilizando Abstract Factory.
    private void crearCombo(FabricaCombo fabrica, String nombre) {

        System.out.println(
            "Combo " + nombre + ": " +
            fabrica.crearBebida().descripcion() + " + " +
            fabrica.crearAlimento().descripcion()
        );
    }

    // Construye una bebida personalizada.
    private void personalizar() {

        BebidaPersonalizada b = new ConstructorBebida()
            .tipo("Latte")
            .tamano("Grande")
            .leche("Deslactosada")
            .extra("Vainilla")
            .construir();

        System.out.println("Bebida personalizada: " + b);
    }

    // Copia un producto utilizando Prototype.
    private void copiarProducto() {

        ProductoMenu original = new ProductoMenu("Muffin", 28);

        ProductoMenu copia = (ProductoMenu) original.copiar();

        copia.cambiarNombre("Muffin de chocolate");
        copia.cambiarPrecio(32);

        System.out.println("Original: " + original);
        System.out.println("Copia: " + copia);
    }
}
