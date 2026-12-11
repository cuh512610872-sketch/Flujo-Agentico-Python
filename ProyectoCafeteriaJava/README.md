# Sistema de pedidos para Cafetería Java

Aplicación de consola en Java que reúne **24 patrones y soluciones de diseño** en un solo proyecto académico. Los primeros doce apartados se conservaron y se agregaron doce casos nuevos para el último parcial. El menú principal contiene 27 opciones, ya que también incluye demostraciones de productos de la cafetería. Cada caso de diseño se ejecuta desde el menú principal y cuenta con una demostración en consola y una prueba automatizada.

## Problema que resuelve el proyecto

En una cafetería se realizan diferentes actividades, como registrar pedidos, preparar bebidas, organizar productos, calcular precios y atender a los clientes. Cuando estas actividades no cuentan con una organización adecuada, el sistema puede volverse difícil de mantener y modificar. Por esta razón, se desarrolla una aplicación en Java que utiliza patrones de diseño para organizar las funciones de una cafetería, facilitar la reutilización del código y mostrar distintas soluciones a problemas comunes de programación.

## Requisitos
- JDK 17 o superior.
- Visual Studio Code o cualquier IDE compatible con Java.
- PowerShell en Windows o una terminal compatible.

## Compilar y ejecutar
Abre la terminal dentro de la carpeta `ProyectoCafeteriaJava` y ejecuta:

```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\\src\\main\\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.principal.Principal
```

## Compilar y ejecutar las pruebas
Desde la misma carpeta:

```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\\src\\main\\java, .\\src\\test\\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.PruebasProyecto
```

Las pruebas imprimen una línea `[OK]` por cada comprobación y terminan con `Todas las pruebas finalizaron correctamente.` si no se presenta ningún error.

## Menú de casos de uso

Las opciones 1 a 15 conservan los ejemplos anteriores. Las opciones nuevas son:

| Opción | Patrón | Caso de uso |
|---:|---|---|
| 16 | DTO | Convierte una entidad Usuario con contraseña en un DTO que solo expone nombre y correo. |
| 17 | Remote Facade | Una consulta de perfil coordina servicios locales de usuarios y pedidos; muestra respuesta parcial si falla pedidos. |
| 18 | Facade | Inicia una película coordinando audio, video y luces mediante una sola llamada. |
| 19 | Proxy | Controla el acceso a un documento y lo carga solo cuando el usuario está autorizado. |
| 20 | Bridge | Combina avisos básicos/urgentes con canales de consola/correo. |
| 21 | Flyweight | Reutiliza iconos de productos por tipo y color, pasando la posición al mostrarlos. |
| 22 | Adapter | Adapta una impresora antigua a la interfaz actual de tickets sin modificar el proveedor. |
| 23 | Composite | Organiza productos y categorías de menú con una interfaz común y recorrido recursivo. |
| 24 | Decorator | Agrega leche y vainilla a un café, combinando decoradores en distinto orden. |
| 25 | Business Delegate | El cliente confirma pedidos mediante un delegado que maneja fallos del servicio simulado. |
| 26 | Extension Object | Un documento obtiene capacidades opcionales de exportación o impresión mediante extensiones. |
| 27 | Role Object | Un empleado conserva su identidad y puede tener simultáneamente roles de barista y cajero. |

## Explicación de los nuevos patrones

### DTO
La entidad de dominio conserva los datos internos del usuario, incluida la contraseña. `UsuarioMapper` construye explícitamente `UsuarioDTO`, que solo contiene nombre y correo. El DTO reduce la exposición de información y evita que la interfaz dependa de toda la entidad. El costo es mantener el mapper cuando cambian los campos de la entidad o del contrato de respuesta.

### Remote Facade
El cliente llama a una única operación de alto nivel, `consultarResumen`. La fachada coordina el servicio de perfil y el servicio de pedidos, simulados localmente. Si pedidos falla, devuelve el perfil con un aviso. En un sistema real seguirían existiendo riesgos de latencia, disponibilidad, autenticación, autorización y seguridad de red.

### Facade
`CineEnCasaFacade.iniciarPelicula` enciende audio y video, ajusta el volumen, atenúa luces y reproduce la película en un orden definido. La fachada oculta la secuencia al cliente, pero no elimina la complejidad de los subsistemas ni debe asumir todas sus responsabilidades.

### Proxy
`DocumentoProxy` y `DocumentoReal` implementan la interfaz `Documento`. El proxy valida autorización antes de crear el recurso real y lo reutiliza en lecturas posteriores. Una política incorrecta puede bloquear usuarios legítimos o permitir accesos indebidos; además, la capa agrega una llamada y mantenimiento.

### Bridge
La abstracción `Notificacion` contiene una referencia a `CanalNotificacion`. Los tipos básica y urgente se combinan con consola y correo, dando cuatro combinaciones sin crear una clase por pareja. La separación agrega más interfaces y clases, por lo que puede ser excesiva en un caso pequeño.

### Flyweight
`IconoCompartido` guarda el estado intrínseco (tipo y color). Las coordenadas son estado extrínseco y se reciben en cada llamada a `mostrar`. `FabricaIconos` mantiene una caché y devuelve la misma instancia para la misma clave. La separación exige administrar cuidadosamente qué datos son compartidos y cuáles pertenecen a cada ubicación.

### Adapter
El cliente utiliza `ImpresoraPedidos`. `AdaptadorImpresora` recibe el componente existente `ImpresoraAntigua`, traduce la operación y delega la impresión. El proveedor no se modifica. La limitación es una capa adicional que debe mantenerse si cambia cualquiera de los contratos.

### Composite
`ElementoMenu` es el contrato común. `ProductoHoja` representa un producto individual y `CategoriaMenu` contiene otros elementos, incluidos otros compuestos. El cliente puede recorrer la estructura recursivamente. La interfaz uniforme facilita el uso, aunque algunas operaciones solo tienen sentido para compuestos.

### Decorator
`CafeBase`, `ConLeche` y `ConVainilla` comparten `BebidaDecorada`. Cada decorador envuelve otro componente, delega y añade descripción y costo. Se muestran dos órdenes de combinación. Muchos envoltorios pueden dificultar seguir el flujo de llamadas.

### Business Delegate
El cliente solicita confirmar un pedido mediante `DelegadoPedidos`, que usa el contrato `ServicioPedidosNegocio` y oculta los detalles del servicio simulado. La demostración incluye éxito y fallo controlado. El delegado debe mantenerse enfocado para no convertirse en una clase con demasiadas responsabilidades.

### Extension Object
`DocumentoCafe` conserva su contrato principal y registra extensiones por tipo. `Exportable` e `Imprimible` son capacidades separadas; la demostración obtiene la primera y maneja explícitamente la ausencia de la segunda. A diferencia de Decorator, Extension Object consulta capacidades opcionales sin envolver el objeto ni cambiar su interfaz principal.

### Role Object
`Empleado` conserva identificador y nombre, y administra objetos que implementan `RolEmpleado`. La misma persona puede tener roles de barista y cajero al mismo tiempo, y los roles se pueden agregar o quitar sin crear subclases de Empleado. A diferencia de Strategy, que intercambia un algoritmo para una tarea, Role Object representa responsabilidades que una entidad puede acumular.

## Estructura del proyecto

```text
ProyectoCafeteriaJava/
├── src/main/java/mx/cafeteria/
│   ├── singleton/ factorymethod/ abstractfactory/ builder/ prototype/
│   ├── patronesextra/ agente/ principal/
│   └── apartadosglobales/CasosUsoNuevos.java
├── src/test/java/mx/cafeteria/PruebasProyecto.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografias/
│   └── uml/
└── pom.xml
```

En `docs/uml/` se conservan dos archivos SVG por cada uno de los 24 patrones y soluciones: uno de clases y otro de secuencia (48 diagramas en total). En `docs/infografias/` se conservan únicamente las doce infografías rediseñadas en SVG a color para los casos nuevos (13 a 24).

## Consideraciones y alcance
- Los casos de Remote Facade y Business Delegate simulan servicios locales; no realizan conexiones de red ni usan credenciales.
- La demostración de correo es una salida simulada por consola, no envía correos reales.
- DTO usa una serialización JSON sencilla para mostrar los campos expuestos; no requiere una biblioteca externa.
- Los ejemplos son académicos y no sustituyen controles de seguridad, persistencia ni disponibilidad de un sistema de producción.
- Las pruebas automatizadas comprueban los comportamientos principales. También se debe ejecutar el menú y revisar visualmente los SVG y las infografías antes de entregar.

## Datos del proyecto
- Estudiante: Diana Carolina Pacheco Granillo
- Materia: Ingeniería de Software
- Docente: Erick Renato Vega Ceron
