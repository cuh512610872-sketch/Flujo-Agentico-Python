
# Patrones creacionales

Los patrones creacionales permiten organizar la forma en que se crean los objetos dentro de un programa. En este proyecto se utilizan cinco patrones aplicados a una cafetería.

## 1. Singleton

`ConfiguracionCafeteria` mantiene una sola instancia con el nombre y el impuesto general de la cafetería.

## 2. Factory Method

Es el patrón principal de esta actividad. Permite crear diferentes tipos de bebidas mediante fábricas concretas.

La clase abstracta `CreadorBebidas` define el método `crearBebida()`. Las fábricas concretas son:

- `FabricaAmericano`: crea un café americano.
- `FabricaCapuchino`: crea un capuchino.
- `FabricaChocolate`: crea un chocolate caliente.

Cada fábrica crea su bebida correspondiente, que implementa la interfaz `Bebida`.

## 3. Abstract Factory

Las fábricas crean familias de productos relacionados, formadas por una bebida y un alimento.

- `FabricaDesayuno`: crea un combo de desayuno.
- `FabricaMerienda`: crea un combo de merienda.

## 4. Builder

`ConstructorBebida` permite construir una bebida personalizada paso a paso, seleccionando características como tipo, tamaño, leche y extra.

## 5. Prototype

`ProductoMenu` permite crear una copia de un producto existente y modificar sus características sin cambiar el producto original.

## Flujo agéntico

`Principal` muestra el menú de la cafetería y recibe la opción seleccionada por el usuario.

Después, `AgenteCasosDeUso` identifica la opción mediante una estructura `switch` y coordina el patrón correspondiente para realizar la acción solicitada.

De esta manera, el programa organiza los diferentes casos de uso de la cafetería.
