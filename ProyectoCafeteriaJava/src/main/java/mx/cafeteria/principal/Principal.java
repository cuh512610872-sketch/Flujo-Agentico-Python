package mx.cafeteria.principal;
import java.util.Scanner;
import mx.cafeteria.singleton.ConfiguracionCafeteria;
import mx.cafeteria.agente.AgenteCasosDeUso;
/** Menú principal del sistema de cafetería. */
public class Principal {
 public static void main(String[] args){
  Scanner entrada=new Scanner(System.in);
  var config=ConfiguracionCafeteria.getInstancia();
  var agente=new AgenteCasosDeUso();
  System.out.println("Bienvenido a "+config.getNombre());
  System.out.println("Impuesto: "+(config.getImpuesto()*100)+"%");
  String opcion;
  do{
   System.out.println("\n1. Café americano\n2. Capuchino\n3. Combo desayuno\n4. Personalizar bebida\n5. Copiar producto\n0. Salir");
   System.out.print("Elige una opción: "); opcion=entrada.nextLine();
   if(!opcion.equals("0")) agente.ejecutar(opcion);
  }while(!opcion.equals("0"));
  System.out.println("Gracias por visitar la cafetería."); entrada.close();
 }
}
