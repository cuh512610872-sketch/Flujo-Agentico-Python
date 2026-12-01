package mx.cafeteria.factorymethod;
/** Clase del módulo factorymethod; implementa una parte del sistema de cafetería. */
public class Capuchino implements Bebida {
 public String getNombre(){return "Capuchino";} public double getPrecio(){return 45;}
 public void preparar(){System.out.println("Preparando capuchino...");}
}
