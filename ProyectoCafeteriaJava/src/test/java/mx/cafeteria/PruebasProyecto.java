package mx.cafeteria;
import mx.cafeteria.singleton.*;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;
/** Pruebas básicas para verificar el comportamiento de los cinco patrones. */
public class PruebasProyecto {
 public static void main(String[] args){
  comprobar(ConfiguracionCafeteria.getInstancia()==ConfiguracionCafeteria.getInstancia(),"Singleton");
  comprobar(new FabricaCapuchino().crearBebida().getNombre().equals("Capuchino"),"Factory Method");
  FabricaCombo f=new FabricaDesayuno();
  comprobar(f.crearAlimento().descripcion().equals("Sándwich de jamón"),"Abstract Factory");
  BebidaPersonalizada b=new ConstructorBebida().tamano("Grande").leche("Avena").construir();
  comprobar(b.toString().contains("Avena"),"Builder");
  ProductoMenu p=new ProductoMenu("Muffin",28), copia=(ProductoMenu)p.copiar();
  copia.cambiarNombre("Muffin especial");
  comprobar(!p.getNombre().equals(copia.getNombre()),"Prototype");
  System.out.println("Todas las pruebas finalizaron correctamente.");
 }
 private static void comprobar(boolean ok,String nombre){
  if(!ok) throw new AssertionError("Falló: "+nombre);
  System.out.println("[OK] "+nombre);
 }
}
