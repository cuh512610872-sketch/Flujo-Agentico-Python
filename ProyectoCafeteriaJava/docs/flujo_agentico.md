# Flujo agéntico del sistema de cafetería

## Objetivo
Organizar e implementar doce ejemplos de patrones de diseño en una aplicación Java de consola, documentando las decisiones, los archivos y las comprobaciones necesarias para revisar el proyecto.

## Entradas
- Requisitos de los doce apartados indicados por el docente.
- Dominio elegido: cafetería y pedidos.
- JDK 17 o superior y repositorio Git.

## Proceso de trabajo
1. Revisar los criterios de aceptación y separar los doce patrones.
2. Relacionar cada patrón con una situación sencilla del sistema de cafetería.
3. Organizar las clases Java por paquetes según el patrón.
4. Conectar las opciones del menú con el coordinador de casos de uso.
5. Preparar pruebas para comprobar creación de objetos, identidad, compatibilidad, validación y reutilización, según corresponda.
6. Documentar los patrones y sus diferencias en el README.
7. Preparar una infografía y dos diagramas UML por patrón.
8. Compilar el código y ejecutar las pruebas automatizadas.
9. Revisar manualmente el menú, la documentación y los archivos visuales antes de entregar.

## Herramientas utilizadas
- **ChatGPT:** apoyo para dividir los requisitos, organizar la estructura, revisar ejemplos y preparar documentación.
- **GitHub:** almacenamiento del proyecto y seguimiento de cambios.
- **Visual Studio Code:** edición y organización del código.
- **JDK:** compilación y ejecución de la aplicación y las pruebas.

## Organización de los entregables
- Código de la aplicación: `src/main/java`.
- Pruebas: `src/test/java/mx/cafeteria/PruebasProyecto.java`.
- Instrucciones y explicación de patrones: `README.md`.
- Documentación del proceso: este archivo.
- Infografías: doce archivos PDF en `docs/infografias/`.
- Diagramas UML: veinticuatro archivos SVG en `docs/uml/`, uno de clases y uno de secuencia por patrón.

## Validación
La validación técnica contempla compilar el proyecto y ejecutar `mx.cafeteria.PruebasProyecto). También es necesario iniciar la aplicación y recorrer las opciones del menú para observar su comportamiento.

La revisión de entrega incluye abrir los doce PDF y los veinticuatro SVG, comprobar que se visualicen correctamente y comparar sus explicaciones con las clases Java. La estudiante debe realizar estas comprobaciones en su equipo antes de entregar.

## Alcance y limitaciones
Los ejemplos están diseñados para explicar los patrones en un proyecto pequeño de consola, no para representar un sistema comercial completo. Algunas implementaciones están pensadas para un flujo secuencial: Singleton y Lazy Initialization no sincronizan su inicialización. Multiton sí sincroniza el método que obtiene las instancias. El Object Pool devuelve `null` cuando no hay pases disponibles. Service Locator informa con una excepción cuando se solicita una clave no registrada.

Los diagramas UML se actualizaron para reflejar los nombres de clases, atributos, métodos y pasos de los ejemplos del proyecto. Aun así, deben abrirse y revisarse visualmente antes de utilizarlos como evidencia final. La actualización de archivos en GitHub no sustituye la comprobación local de compilación, ejecución y visualización.
