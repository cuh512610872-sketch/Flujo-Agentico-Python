package mx.cafeteria.factorymethod;
public class Capuchino implements Bebida {
 public String getNombre(){return "Capuchino";} public double getPrecio(){return 45;}
 public void preparar(){System.out.println("Preparando capuchino...");}
}
