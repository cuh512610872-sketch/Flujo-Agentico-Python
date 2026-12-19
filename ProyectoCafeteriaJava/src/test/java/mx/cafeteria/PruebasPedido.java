package mx.cafeteria;

import mx.cafeteria.pedidos.Pedido;

/** Pruebas ejecutables sin dependencias externas. */
public class PruebasPedido {
    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        System.out.println("[OK] " + nombre);
    }
    private static boolean rechaza(String nombre, int cantidad, int precio) {
        try { new Pedido(nombre, cantidad, precio); return false; }
        catch (IllegalArgumentException e) { return true; }
    }
    public static void main(String[] args) {
        Pedido p = new Pedido("Café", 2, 5000);
        comprobar(p.getSubtotal() == 10000, "Subtotal");
        comprobar(p.getImpuesto() == 1600, "Impuesto");
        comprobar(p.getTotal() == 11600, "Total");
        comprobar(p.getCantidad() == 2, "Cantidad");
        comprobar("Café".equals(p.getProducto()), "Producto");
        comprobar(rechaza("Café", 0, 5000), "Cantidad cero");
        comprobar(rechaza("Café", 100, 5000), "Cantidad superior al límite");
        comprobar(rechaza(null, 1, 5000), "Producto nulo");
        comprobar(rechaza(" ", 1, 5000), "Producto vacío");
        comprobar(rechaza("Café", 1, 0), "Precio inválido");
        comprobar(new Pedido("Café", 99, 5000).getTotal() == 574200, "Límite superior");
        System.out.println("Pruebas de pedidos correctas.");
    }
}
