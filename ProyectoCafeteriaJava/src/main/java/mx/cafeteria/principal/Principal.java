package mx.cafeteria.principal;

import java.util.Scanner;
import mx.cafeteria.pedidos.RegistroPedido;
import mx.cafeteria.singleton.ConfiguracionCafeteria;
import mx.cafeteria.agente.AgenteCasosDeUso;

/** Menú principal del sistema de cafetería. */
public class Principal {

    /** Inicia el sistema y permite elegir los casos de uso. */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        var config = ConfiguracionCafeteria.getInstancia();
        var agente = new AgenteCasosDeUso();
        String opcion;

        imprimirEncabezado(config.getImpuesto());

        do {
            imprimirMenu();
            System.out.print("  Opción: ");
            opcion = entrada.nextLine().trim();

            if (!opcion.equals("0")) {
                if (opcion.equals("28")) RegistroPedido.ejecutar(entrada);
                else agente.ejecutar(opcion);
            }
        } while (!opcion.equals("0"));

        System.out.println();
        System.out.println("  ¡Gracias por visitar CAFETERÍA JAVA!");
        System.out.println("  Vuelve pronto.");
        entrada.close();
    }

    /** Muestra el nombre del sistema y el impuesto configurado. */
    private static void imprimirEncabezado(double impuesto) {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                       CAFETERÍA JAVA                       ║");
        System.out.println("║                    Sistema de pedidos                       ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.printf("║  Impuesto aplicado: %-40s ║%n", (impuesto * 100) + "%");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    /** Organiza las 27 opciones en secciones para facilitar su lectura. */
    private static void imprimirMenu() {
        System.out.println();
        System.out.println("┌────────────────────────── MENÚ PRINCIPAL ──────────────────────────┐");
        System.out.println("│                                                                     │");
        System.out.println("│  [ PRODUCTOS ]                                                      │");
        System.out.println("│   1. Café americano       2. Capuchino          3. Chocolate         │");
        System.out.println("│   4. Desayuno              5. Merienda           6. Personalizar      │");
        System.out.println("│   7. Copiar producto                                               │");
        System.out.println("│                                                                     │");
        System.out.println("│  [ PATRONES Y CASOS ANTERIORES ]                                    │");
        System.out.println("│   8. Dependency Injection   9. Static Factory   10. Simple Factory   │");
        System.out.println("│  11. Object Pool           12. Lazy Initialization                 │");
        System.out.println("│  13. Multiton              14. Service Locator   15. Té del día      │");
        System.out.println("│                                                                     │");
        System.out.println("│  [ NUEVOS CASOS DE USO ]                                            │");
        System.out.println("│  16. DTO                   17. Remote Facade    18. Facade           │");
        System.out.println("│  19. Proxy                 20. Bridge           21. Flyweight        │");
        System.out.println("│  22. Adapter               23. Composite        24. Decorator        │");
        System.out.println("│  25. Business Delegate     26. Extension Object 27. Role Object      │");
        System.out.println("│                                                                     │");
        System.out.println("├─────────────────────────────────────────────────────────────────────┤");
        System.out.println("│  28. Registrar pedido                                               │");
        System.out.println("│   0. Salir                                                          │");
        System.out.println("└─────────────────────────────────────────────────────────────────────┘");
    }
}
