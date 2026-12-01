package mx.cafeteria.principal;

import java.util.Scanner;
import mx.cafeteria.agente.AgenteCasosDeUso;

/** Punto de entrada: muestra el menú y envía las opciones al agente. */
public class Principal {

    /** Inicia el sistema y mantiene el menú activo hasta que el usuario salga. */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        AgenteCasosDeUso agente = new AgenteCasosDeUso();
        String opcion;

        System.out.println("Bienvenido al Sistema de pedidos para Cafetería Java");
        do {
            System.out.println("\n1. Café americano"
                    + "\n2. Capuchino"
                    + "\n3. Combo desayuno"
                    + "\n4. Personalizar bebida"
                    + "\n5. Copiar producto"
                    + "\n6. Consultar configuración Singleton"
                    + "\n0. Salir");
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
