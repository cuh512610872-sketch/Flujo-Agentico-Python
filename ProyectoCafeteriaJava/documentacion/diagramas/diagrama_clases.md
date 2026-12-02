
# Diagramas UML

## Diagrama general de clases

```mermaid
classDiagram
    class ConfiguracionCafeteria

    class Bebida {
        <<interface>>
        +getNombre()
        +getPrecio()
        +preparar()
    }

    class CreadorBebidas {
        <<abstract>>
        +crearBebida()
    }

    CreadorBebidas <|-- FabricaAmericano
    CreadorBebidas <|-- FabricaCapuchino
    CreadorBebidas <|-- FabricaChocolate

    Bebida <|.. CafeAmericano
    Bebida <|.. Capuchino
    Bebida <|.. ChocolateCaliente

    class FabricaCombo {
        <<interface>>
        +crearBebida()
        +crearAlimento()
    }

    FabricaCombo <|.. FabricaDesayuno
    FabricaCombo <|.. FabricaMerienda

    class ConstructorBebida {
        +tipo()
        +tamano()
        +leche()
        +extra()
        +construir()
    }

    class Producto {
        <<interface>>
        +copiar()
    }

    Producto <|.. ProductoMenu
```

## Diagrama del flujo

```mermaid
flowchart TD
    A[Inicio] --> B[Obtener configuración Singleton]
    B --> C[Mostrar menú]
    C --> D[Usuario elige una opción]
    D --> E[Agente identifica el caso de uso]
    E --> F{¿Qué opción eligió?}

    F -->|1 Café americano| G[Factory Method: crear americano]
    F -->|2 Capuchino| H[Factory Method: crear capuchino]
    F -->|3 Chocolate caliente| I[Factory Method: crear chocolate]
    F -->|4 Combo desayuno| J[Abstract Factory: crear combo desayuno]
    F -->|5 Combo merienda| K[Abstract Factory: crear combo merienda]
    F -->|6 Personalizar bebida| L[Builder: construir bebida]
    F -->|7 Copiar producto| M[Prototype: copiar producto]
    F -->|0 Salir| N[Fin]

    G --> O[Mostrar resultado]
    H --> O
    I --> O
    J --> O
    K --> O
    L --> O
    M --> O

    O --> C
```
