package mx.cafeteria.factorymethod;
public class CafeAmericano implements Bebida {
 public String getNombre(){return "Café americano";} public double getPrecio(){return 30;}
 public void preparar(){System.out.println("Preparando café americano...");}
}
