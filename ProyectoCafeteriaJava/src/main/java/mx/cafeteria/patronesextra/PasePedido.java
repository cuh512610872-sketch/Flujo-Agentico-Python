package mx.cafeteria.patronesextra;
/** Objeto reutilizable administrado por Object Pool. */
public class PasePedido {
    private int numero;
    private boolean ocupado;
    public void asignar(int numero) { this.numero = numero; this.ocupado = true; }
    public void liberar() { this.ocupado = false; }
    public int getNumero() { return numero; }
    public boolean estaOcupado() { return ocupado; }
}