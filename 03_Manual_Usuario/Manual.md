# Manual de usuario — Cafetería Java

## Requisitos
Instalar JDK 17 o superior. Descargar el JAR desde una ejecución exitosa de GitHub Actions.

## Inicio
En la terminal ejecutar `java -jar cafeteria-java.jar`. Se muestra el menú principal.

## Registrar un pedido
1. Escribir 28 y presionar Enter.
2. Elegir 1 (americano), 2 (capuchino) o 3 (chocolate).
3. Escribir una cantidad entera de 1 a 99.
4. Revisar el subtotal, impuesto del 16 % y total.
5. Volver al menú. Escribir 0 para salir.

## Errores frecuentes
Una opción de bebida no válida muestra un aviso. Una cantidad fuera del rango o que no sea entera se rechaza. Repetir la operación desde el menú. Si Java no se reconoce, comprobar `java -version` e instalar el JDK.

## Alcance
Los pedidos no se guardan al cerrar. No se realizan pagos ni control de inventario. Los demás apartados son demostraciones de patrones de diseño.

## Evidencias
Agregar capturas reales del menú, un pedido correcto y una entrada inválida después de ejecutar la versión final. No se incluyen capturas simuladas.
