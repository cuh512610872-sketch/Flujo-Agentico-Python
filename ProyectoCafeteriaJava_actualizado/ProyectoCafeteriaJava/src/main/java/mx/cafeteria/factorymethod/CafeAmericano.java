package mx.cafeteria.factorymethod;
/** Clase del módulo factorymethod; implementa una parte del sistema de cafetería. */
public class CafeAmericano implements Bebida {
 public String getNombre(){return "Café americano";} public double getPrecio(){return 30;}
 public void preparar(){System.out.println("Preparando café americano...");}
}
