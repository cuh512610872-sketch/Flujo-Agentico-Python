# Patrones creacionales

1. **Singleton:** `ConfiguracionCafeteria` mantiene una sola instancia con el nombre y el impuesto general.
2. **Factory Method:** las fábricas concretas crean bebidas como americano y capuchino.
3. **Abstract Factory:** las fábricas crean familias de productos relacionados: bebida y alimento para desayuno o merienda.
4. **Builder:** `ConstructorBebida` construye una bebida personalizada paso a paso.
5. **Prototype:** `ProductoMenu` permite copiar un producto existente y modificar la copia.

## Flujo agéntico
`AgenteCasosDeUso` recibe la opción seleccionada, identifica el caso de uso y coordina el patrón creacional correspondiente. `Principal` muestra el menú y entrega la opción al agente.
