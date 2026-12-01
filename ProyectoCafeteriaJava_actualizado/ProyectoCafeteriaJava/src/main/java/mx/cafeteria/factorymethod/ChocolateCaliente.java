package mx.cafeteria.factorymethod;
/** Clase del módulo factorymethod; implementa una parte del sistema de cafetería. */
public class ChocolateCaliente implements Bebida {
 public String getNombre(){return "Chocolate caliente";} public double getPrecio(){return 38;}
 public void preparar(){System.out.println("Preparando chocolate caliente...");}
}
