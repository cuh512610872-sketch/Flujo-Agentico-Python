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
 Bebida <|.. CafeAmericano
 Bebida <|.. Capuchino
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
 E --> F{Patrón necesario}
 F --> G[Factory Method: bebida]
 F --> H[Abstract Factory: combo]
 F --> I[Builder: personalizar]
 F --> J[Prototype: copiar]
 G --> K[Mostrar resultado]
 H --> K
 I --> K
 J --> K
 K --> L{Salir}
 L -->|No| C
 L -->|Sí| M[Fin]
```
