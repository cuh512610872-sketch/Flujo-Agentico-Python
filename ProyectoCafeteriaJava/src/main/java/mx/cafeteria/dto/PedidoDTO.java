package mx.cafeteria.dto;

/**
 * DTO que transporta la informacion basica de un pedido.
 * No contiene la logica interna del pedido; solamente sus datos.
 */
public class PedidoDTO {

    private int numeroPedido;
    private String nombreCliente;
    private String producto;
    private double total;

    public PedidoDTO(int numeroPedido, String nombreCliente,
                     String producto, double total) {
        this.numeroPedido = numeroPedido;
        this.nombreCliente = nombreCliente;
        this.producto = producto;
        this.total = total;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getProducto() {
        return producto;
    }

    public double getTotal() {
        return total;
    }
}
