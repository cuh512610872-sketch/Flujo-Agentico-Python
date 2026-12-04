# Flujo agéntico del sistema de cafetería

## Objetivo
Coordinar desde un menú los casos de uso de una cafetería y demostrar doce patrones de diseño dentro de una sola aplicación Java.

## Flujo general
1. `Principal` muestra el menú y recibe la opción escrita.
2. `AgenteCasosDeUso` interpreta la opción.
3. El agente selecciona la fábrica, servicio u objeto que corresponde.
4. El patrón ejecuta la tarea: crear una bebida, armar un combo, personalizar, copiar, notificar o administrar recursos.
5. El resultado se muestra en consola.
6. El menú vuelve a aparecer hasta que se elige salir.

## Distribución de patrones
- Opciones 1 a 7: Singleton, Factory Method, Abstract Factory, Builder y Prototype.
- Opción 8: Dependency Injection, al entregar un servicio al gestor mediante el constructor.
- Opción 9: Static Factory Method, mediante métodos estáticos de creación.
- Opción 10: Simple Factory, que elige una bebida según el texto recibido.
- Opción 11: Object Pool, que presta y libera pases reutilizables.
- Opción 12: Lazy Initialization, que carga el catálogo solo al solicitarlo.
- Opción 13: Multiton, que conserva una instancia de caja por sucursal.
- Opción 14: Service Locator, que registra y localiza el servicio de notificaciones.

## Pruebas
`PruebasProyecto` verifica condiciones básicas de creación, reutilización, carga diferida, instancias por sucursal y localización de servicios.