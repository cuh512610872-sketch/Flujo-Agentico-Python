# Flujo agéntico del sistema de cafetería

## Objetivo
Ampliar el proyecto existente de Cafetería Java con doce casos de uso adicionales del último parcial, sin eliminar ni reemplazar los doce patrones que ya estaban implementados.

## Entradas
- Requisitos y criterios de aceptación de los doce apartados nuevos: DTO, Remote Facade, Facade, Proxy, Bridge, Flyweight, Adapter, Composite, Decorator, Business Delegate, Extension Object y Role Object.
- Proyecto Java existente, su menú, pruebas y documentación.
- JDK 17 o superior y repositorio Git.

## Pasos del flujo
1. Revisar el árbol del repositorio y leer las clases principales, el coordinador, las pruebas y el README existentes.
2. Conservar los paquetes y las implementaciones anteriores.
3. Agregar los nuevos roles y demostraciones en el paquete `mx.cafeteria.apartadosglobales`.
4. Conectar cada demostración al agente de casos de uso y asignar opciones nuevas al menú, sin cambiar las opciones anteriores.
5. Agregar pruebas de aceptación para los doce casos nuevos y conservar las comprobaciones de los patrones anteriores.
6. Actualizar README con el problema, la solución, los límites, los riesgos y la forma de ejecutar cada apartado.
7. Preparar dos diagramas SVG (clases y secuencia) y una infografía SVG a color por cada uno de los doce casos nuevos. En la carpeta de infografías conservar únicamente los doce diseños nuevos (13 a 24); los diagramas UML de los 24 apartados permanecen en `docs/uml/`.
8. Compilar el proyecto completo y ejecutar todas las pruebas.
9. Revisar manualmente las salidas del menú, los diagramas, las infografías y la correspondencia entre documentación y código.

## Agentes y herramientas utilizadas
- **ChatGPT:** apoyo para analizar requisitos, proponer la estructura de los casos de uso, redactar código y documentación, y revisar criterios de aceptación.
- **GitHub:** repositorio, historial de cambios y automatización de compilación/pruebas.
- **Visual Studio Code:** revisión y edición local.
- **JDK:** compilación y ejecución de Java.

## Archivos generados o modificados
- Nuevo código: `src/main/java/mx/cafeteria/apartadosglobales/CasosUsoNuevos.java`.
- Coordinación: `src/main/java/mx/cafeteria/agente/AgenteCasosDeUso.java`.
- Menú: `src/main/java/mx/cafeteria/principal/Principal.java`.
- Pruebas: `src/test/java/mx/cafeteria/PruebasProyecto.java`.
- Documentación: `README.md` y este archivo.
- UML: archivos SVG de clases y secuencia para cada uno de los doce apartados nuevos, en `docs/uml/`.
- Infografías: doce archivos SVG a color, uno por cada apartado nuevo (13 a 24), en `docs/infografias/`.

## Validación humana
La estudiante debe ejecutar los comandos del README en su equipo, recorrer las opciones nuevas del menú y comprobar que las pruebas terminan correctamente. También debe abrir cada SVG y cada infografía para revisar que el texto sea legible y que los roles y secuencias coincidan con el código. La automatización de GitHub complementa, pero no sustituye, esa revisión humana.

## Alcance y limitaciones
Las llamadas remotas se simulan localmente, sin red ni credenciales. El canal de correo se representa con mensajes de consola. La serialización DTO es deliberadamente sencilla y no incorpora una biblioteca JSON. Los ejemplos son educativos, no servicios de producción. La revisión final de los diagramas y de las infografías debe realizarse visualmente.

## Funcionamiento real del agente en el programa

El agente recibe la opción que escribe la persona en el menú. La clase `Principal` muestra las opciones, lee la respuesta y, mientras no sea `0`, envía esa opción al método `ejecutar(opcion)` de `AgenteCasosDeUso`.

El método `ejecutar` utiliza una estructura `switch` para identificar la opción y llamar al caso de uso correspondiente. De esta manera, el agente funciona como coordinador de las demostraciones del sistema; no selecciona por sí solo una opción ni utiliza inteligencia artificial para decidirla.

- **Opciones 1 a 7:** muestran productos y operaciones de la cafetería, como crear bebidas, combos, personalizar y copiar productos.
- **Opciones 8 a 15:** ejecutan demostraciones de casos y patrones anteriores.
- **Opciones 16 a 27:** ejecutan, en orden, DTO, Remote Facade, Facade, Proxy, Bridge, Flyweight, Adapter, Composite, Decorator, Business Delegate, Extension Object y Role Object.
- **Opción 0:** termina el ciclo del menú y muestra el mensaje de despedida.
- **Opción no reconocida:** el agente muestra el mensaje `Opción no válida.`.

## Relación entre las clases principales

- `Principal`: presenta el menú, recibe la opción y controla el ciclo hasta que la persona decide salir.
- `AgenteCasosDeUso`: recibe la opción y coordina la ejecución mediante `switch`.
- `CasosUsoNuevos`: contiene las demostraciones y métodos de prueba de los doce casos nuevos.
- `PruebasProyecto`: comprueba el funcionamiento de los casos implementados.

## Alcance real de las demostraciones

Los casos se desarrollan como ejemplos educativos que se ejecutan localmente. Por ejemplo, Remote Facade utiliza servicios locales simulados; Business Delegate controla respuestas de un servicio simulado; y los canales de Bridge muestran mensajes en consola. Por ello, estas demostraciones explican la estructura y el comportamiento de los patrones, pero no representan conexiones con servicios externos reales.

El agente tampoco aprende ni decide de manera autónoma qué patrón aplicar: la persona selecciona una opción del menú y el agente dirige esa opción al método correspondiente. Esta aclaración permite describir el funcionamiento implementado sin atribuirle capacidades que el código no contiene.
