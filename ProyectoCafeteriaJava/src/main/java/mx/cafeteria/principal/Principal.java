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
            System.out.println("\nPRODUCTOS");
            System.out.println("  1. Café americano");
            System.out.println("  2. Capuchino");
            System.out.println("  3. Chocolate caliente");
            System.out.println("  4. Combo desayuno");
            System.out.println("  5. Combo merienda");
            System.out.println("  6. Personalizar bebida");
            System.out.println("  7. Copiar producto");

            System.out.println("\nPATRONES DE DISEÑO");
            System.out.println("  8. Dependency Injection");
            System.out.println("  9. Static Factory Method");
            System.out.println(" 10. Simple Factory");
            System.out.println(" 11. Object Pool");
            System.out.println(" 12. Lazy Initialization");
            System.out.println(" 13. Multiton");
            System.out.println(" 14. Service Locator");

            System.out.println("\n  0. Salir");
            System.out.println("====================================");
            System.out.print("Selecciona una opción: ");

            opcion = entrada.nextLine();
            if (!opcion.equals("0")) {
                agente.ejecutar(opcion);
            }
        } while (!opcion.equals("0"));

        System.out.println("\nGracias por visitar la cafetería.");
        entrada.close();
    }
}
