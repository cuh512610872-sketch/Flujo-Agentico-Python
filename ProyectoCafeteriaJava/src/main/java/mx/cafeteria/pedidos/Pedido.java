package mx.cafeteria.pedidos;

/** Pedido de una sola bebida. Los precios se expresan en centavos. */
public final class Pedido {
    private final String producto;
    private final int cantidad;
    private final int precioUnitario;

    public Pedido(String producto, int cantidad, int precioUnitario) {
        if (producto == null || producto.trim().isEmpty() || cantidad < 1 || cantidad > 99 || precioUnitario <= 0)
            throw new IllegalArgumentException("Datos de pedido no válidos.");
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }
    public String getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public int getSubtotal() { return cantidad * precioUnitario; }
    public int getImpuesto() { return (int) Math.round(getSubtotal() * 0.16); }
    public int getTotal() { return getSubtotal() + getImpuesto(); }
}
