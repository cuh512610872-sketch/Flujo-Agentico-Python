# Diagramas UML - Proyecto Cafetería Java

## Diagrama de clases: patrón Builder

Este diagrama muestra cómo se construye una bebida personalizada paso a paso. `ConstructorBebida` configura las características y crea el objeto final `BebidaPersonalizada`.

```mermaid
classDiagram
    class ConstructorBebida {
        -String tipo
        -String tamano
        -String leche
        -String extra
        +tipo(String tipo) ConstructorBebida
        +tamano(String tamano) ConstructorBebida
        +leche(String leche) ConstructorBebida
        +extra(String extra) ConstructorBebida
        +construir() BebidaPersonalizada
    }

    class BebidaPersonalizada {
        -String tipo
        -String tamano
        -String leche
        -String extra
        +toString() String
    }

    ConstructorBebida ..> BebidaPersonalizada : construye
```

## Diagrama del flujo agéntico

El usuario selecciona la opción de personalizar bebida. `Principal` envía la opción a `AgenteCasosDeUso`, que coordina la construcción mediante `ConstructorBebida`.

```mermaid
flowchart TD
    A[Inicio] --> B[Principal muestra el menú]
    B --> C[Usuario selecciona una opción]
    C --> D[AgenteCasosDeUso recibe la opción]
    D --> E{¿Qué opción eligió?}
    E -->|6 Personalizar bebida| F[Crear ConstructorBebida]
    F --> G[Configurar tipo]
    G --> H[Configurar tamaño]
    H --> I[Configurar leche]
    I --> J[Configurar extra]
    J --> K[Ejecutar construir]
    K --> L[Obtener BebidaPersonalizada]
    L --> M[Mostrar bebida]
    M --> B
    E -->|Otra opción| N[Ejecutar el caso de uso correspondiente]
    N --> B
    E -->|0 Salir| O[Fin]
```

## Diagrama general de patrones del proyecto

El proyecto conserva los cinco patrones creacionales. Builder es el patrón principal de esta actividad.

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
        -String tipo
        -String tamano
        -String leche
        -String extra
        +tipo(String) ConstructorBebida
        +tamano(String) ConstructorBebida
        +leche(String) ConstructorBebida
        +extra(String) ConstructorBebida
        +construir() BebidaPersonalizada
    }

    class BebidaPersonalizada {
        -String tipo
        -String tamano
        -String leche
        -String extra
        +toString() String
    }

    ConstructorBebida ..> BebidaPersonalizada : construye

    class Producto {
        <<interface>>
        +copiar()
    }

    Producto <|.. ProductoMenu
```
