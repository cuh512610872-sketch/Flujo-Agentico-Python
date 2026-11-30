package mx.cafeteria.factorymethod;
public class ChocolateCaliente implements Bebida {
 public String getNombre(){return "Chocolate caliente";} public double getPrecio(){return 38;}
 public void preparar(){System.out.println("Preparando chocolate caliente...");}
}
