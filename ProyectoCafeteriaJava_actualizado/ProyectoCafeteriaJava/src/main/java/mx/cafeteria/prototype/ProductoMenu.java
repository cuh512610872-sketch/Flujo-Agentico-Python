package mx.cafeteria.prototype;
/** Prototype: permite copiar productos existentes del menú. */
public class ProductoMenu implements Producto {
 private String nombre; private double precio;
 public ProductoMenu(String n,double p){nombre=n;precio=p;}
 public Producto copiar(){return new ProductoMenu(nombre,precio);}
 public void cambiarNombre(String n){nombre=n;} public void cambiarPrecio(double p){precio=p;}
 public String getNombre(){return nombre;}
 public String toString(){return nombre+" - $"+String.format("%.2f",precio);}
}
