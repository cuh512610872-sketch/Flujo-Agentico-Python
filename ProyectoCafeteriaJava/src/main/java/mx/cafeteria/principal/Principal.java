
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

        System.out.println("Bienvenido a " + config.getNombre());
        System.out.println("Impuesto: " + (config.getImpuesto() * 100) + "%");

        String opcion;

        do {

            System.out.println("\n===== MENÚ DE CAFETERÍA =====");
            System.out.println("1. Café americano");
            System.out.println("2. Capuchino");
            System.out.println("3. Chocolate caliente");
            System.out.println("4. Combo desayuno");
            System.out.println("5. Combo merienda");
            System.out.println("6. Personalizar bebida");
            System.out.println("7. Copiar producto");
            System.out.println("0. Salir");

            System.out.print("Elige una opción: ");

            opcion = entrada.nextLine();

            if (!opcion.equals("0")) {
                agente.ejecutar(opcion);
            }

        } while (!opcion.equals("0"));

        System.out.println("Gracias por visitar la cafetería.");

        entrada.close();
    }
}
