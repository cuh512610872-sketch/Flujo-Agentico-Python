# Diseño de software

Arquitectura de consola por responsabilidades. Principal administra el menú; RegistroPedido coordina la entrada y selección; Pedido encapsula cantidad y cálculo; CreadorBebidas define Factory Method y sus fábricas concretas crean bebidas. El acoplamiento al contrato de fábrica permite añadir bebidas sin cambiar el cálculo; el menú sí requiere actualización para nuevas opciones. Pedido tiene alta cohesión al concentrar las reglas de importes. RegistroPedido depende de Scanner y de las fábricas; separar entrada y lógica permitiría pruebas de interfaz más simples.

## Datos y seguridad
Pedido contiene producto, cantidad y precio unitario en centavos. Los datos son transitorios, no hay base de datos ni credenciales. Se validan cantidades y opciones. No se afirma seguridad de producción ni autenticación.

## Despliegue
JDK 17 o superior, terminal local. CI compila y ejecuta pruebas; empaqueta un JAR. El artefacto debe verificarse antes de liberarse.

## Patrones y refactorización
Factory Method: CreadorBebidas declara crearBebida y las fábricas concretas crean productos. Se utiliza en el registro. El código anterior mostraba ejemplos de productos por separado; la incorporación de Pedido concentra el cálculo y la validación en un modelo independiente de la consola. Comparar el historial de la rama y ejecutar pruebas de regresión antes de aceptar el cambio.
## Limitaciones
Sin inventario, persistencia, pagos ni autenticación. Los patrones adicionales son ejemplos académicos; algunos simulan servicios locales.
