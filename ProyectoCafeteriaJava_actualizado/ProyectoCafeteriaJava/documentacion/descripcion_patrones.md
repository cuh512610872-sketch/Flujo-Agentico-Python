# Documentación del patrón Singleton y caso de uso

## Patrón principal: Singleton
Singleton es un patrón de diseño creacional que permite que una clase tenga una sola instancia y ofrece un punto de acceso para obtenerla.

En este proyecto, `ConfiguracionCafeteria` almacena el nombre de la cafetería y el impuesto general. Su constructor es privado para evitar que otras clases creen objetos directamente. El método estático `getInstancia()` crea la instancia la primera vez que se solicita y devuelve la misma instancia en las llamadas posteriores.

## Caso de uso: consultar configuración de la cafetería

**Actor:** usuario del sistema.

**Precondición:** el programa está ejecutándose y muestra el menú principal.

**Flujo principal:**
1. El usuario selecciona la opción 6.
2. `Principal` envía la opción al `AgenteCasosDeUso`.
3. El agente ejecuta el caso de uso de consulta.
4. El agente solicita la instancia mediante `ConfiguracionCafeteria.getInstancia()`.
5. El sistema muestra el nombre de la cafetería, el impuesto y la confirmación de instancia única.

**Resultado:** el usuario consulta los datos generales almacenados en una única instancia compartida.

## Flujo agéntico
`Principal` recibe la selección y la entrega a `AgenteCasosDeUso`. El agente interpreta la opción y coordina la operación con la clase Singleton. En este proyecto, el agente es un componente de software basado en reglas; no utiliza inteligencia artificial autónoma.

## Patrones complementarios conservados
- **Factory Method:** las fábricas concretas crean bebidas.
- **Abstract Factory:** las fábricas crean familias de productos para combos.
- **Builder:** construye bebidas personalizadas paso a paso.
- **Prototype:** permite copiar productos existentes.

Estos patrones se conservan como ejemplos adicionales. El objetivo principal de la entrega actual es Singleton.
