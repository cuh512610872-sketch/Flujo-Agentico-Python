package mx.cafeteria.pedidos;

import java.util.Scanner;
import mx.cafeteria.agente.AgenteCasosDeUso;
import mx.cafeteria.factorymethod.*;

/** Registro interactivo de un pedido de una bebida, sin persistencia. */
public final class RegistroPedido {
    private RegistroPedido() {}
    public static void ejecutar(Scanner entrada) {
        System.out.println("Bebidas: 1. Americano  2. Capuchino  3. Chocolate");
        System.out.print("Producto: ");
        if (!entrada.hasNextLine()) return;
        String opcion = entrada.nextLine().trim();
        CreadorBebidas fabrica;
        switch (opcion) {
            case "1": fabrica = new FabricaAmericano(); break;
            case "2": fabrica = new FabricaCapuchino(); break;
            case "3": fabrica = new FabricaChocolate(); break;
            default: System.out.println("Producto no válido."); return;
        }
        System.out.print("Cantidad (1 a 99): ");
        if (!entrada.hasNextLine()) return;
        try {
            int cantidad = Integer.parseInt(entrada.nextLine().trim());
            Bebida bebida = fabrica.crearBebida();
            Pedido pedido = new Pedido(bebida.getNombre(), cantidad, (int) Math.round(bebida.getPrecio() * 100));
            System.out.printf(java.util.Locale.US, "Pedido: %d x %s%nSubtotal: $%.2f%nImpuesto: $%.2f%nTotal: $%.2f%n",
                pedido.getCantidad(), pedido.getProducto(), pedido.getSubtotal()/100.0,
                pedido.getImpuesto()/100.0, pedido.getTotal()/100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Cantidad no válida. Escribe un entero entre 1 y 99.");
        }
    }
}
