package mx.cafeteria.principal;

import java.util.Scanner;
import mx.cafeteria.singleton.ConfiguracionCafeteria;
import mx.cafeteria.agente.AgenteCasosDeUso;

/** Menú principal del sistema de cafetería. */
public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        var config = ConfiguracionCafeteria.getInstancia();
        var agente = new AgenteCasosDeUso();
        System.out.println("==================================");
        System.out.println("          CAFETERÍA JAVA");
        System.out.println("       Sistema de pedidos");
        System.out.println("==================================");
        System.out.println("Impuesto: " + (config.getImpuesto() * 100) + "%");
        String opcion;
        do {
            System.out.println("\n========== MENÚ PRINCIPAL ==========");
            System.out.println("PRODUCTOS: 1 Americano | 2 Capuchino | 3 Chocolate | 4 Desayuno | 5 Merienda | 6 Personalizar | 7 Copiar");
            System.out.println("PATRONES ANTERIORES: 8 Dependency Injection | 9 Static Factory | 10 Simple Factory | 11 Object Pool | 12 Lazy Initialization | 13 Multiton | 14 Service Locator | 15 Té del día");
            System.out.println("\nNUEVOS CASOS DE USO:");
            System.out.println("16 DTO | 17 Remote Facade | 18 Facade | 19 Proxy | 20 Bridge | 21 Flyweight");
            System.out.println("22 Adapter | 23 Composite | 24 Decorator | 25 Business Delegate | 26 Extension Object | 27 Role Object");
            System.out.println("0 Salir");
            System.out.print("Selecciona una opción: ");
            opcion = entrada.nextLine();
            if (!opcion.equals("0")) agente.ejecutar(opcion);
        } while (!opcion.equals("0"));
        System.out.println("\nGracias por visitar la cafetería.");
        entrada.close();
    }
}