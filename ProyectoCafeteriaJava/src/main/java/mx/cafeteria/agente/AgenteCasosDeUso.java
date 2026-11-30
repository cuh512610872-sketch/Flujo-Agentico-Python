package mx.cafeteria.agente;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;
/** Coordina el flujo: identifica el caso de uso y utiliza el patrón correspondiente. */
public class AgenteCasosDeUso {
 public void ejecutar(String opcion){
  switch(opcion){
   case "1" -> crearBebida(new FabricaAmericano());
   case "2" -> crearBebida(new FabricaCapuchino());
   case "3" -> crearCombo(new FabricaDesayuno(),"desayuno");
   case "4" -> personalizar();
   case "5" -> copiarProducto();
   default -> System.out.println("Opción no válida.");
  }
 }
 private void crearBebida(CreadorBebidas fabrica){
  Bebida b=fabrica.crearBebida(); b.preparar();
  System.out.println(b.getNombre()+" - $"+b.getPrecio());
 }
 private void crearCombo(FabricaCombo f,String nombre){
  System.out.println("Combo "+nombre+": "+f.crearBebida().descripcion()+" + "+f.crearAlimento().descripcion());
 }
 private void personalizar(){
  BebidaPersonalizada b=new ConstructorBebida().tipo("Latte").tamano("Grande").leche("Deslactosada").extra("Vainilla").construir();
  System.out.println("Bebida personalizada: "+b);
 }
 private void copiarProducto(){
  ProductoMenu original=new ProductoMenu("Muffin",28);
  ProductoMenu copia=(ProductoMenu)original.copiar();
  copia.cambiarNombre("Muffin de chocolate"); copia.cambiarPrecio(32);
  System.out.println("Original: "+original); System.out.println("Copia: "+copia);
 }
}
