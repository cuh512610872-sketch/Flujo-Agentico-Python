# Diagramas del registro de pedidos

## Clases
```mermaid
classDiagram
Principal --> RegistroPedido
RegistroPedido --> CreadorBebidas
RegistroPedido --> Pedido
CreadorBebidas <|-- FabricaAmericano
CreadorBebidas <|-- FabricaCapuchino
CreadorBebidas <|-- FabricaChocolate
class Pedido {
  -String producto
  -int cantidad
  -int precioUnitario
  +getSubtotal() int
  +getImpuesto() int
  +getTotal() int
}
```

## Secuencia
```mermaid
sequenceDiagram
actor Cajero
Cajero->>Principal: Seleccionar 28
Principal->>RegistroPedido: ejecutar
Cajero->>RegistroPedido: Bebida y cantidad
RegistroPedido->>CreadorBebidas: crearBebida
RegistroPedido->>Pedido: Crear y validar
RegistroPedido->>Pedido: Calcular total
RegistroPedido-->>Cajero: Mostrar importe
```

## Flujo
```mermaid
flowchart TD
A[Menú] --> B[Seleccionar bebida]
B --> C{Opción válida}
C -->|No| D[Aviso]
C -->|Sí| E[Ingresar cantidad]
E --> F{Cantidad 1 a 99}
F -->|No| D
F -->|Sí| G[Calcular y mostrar total]
D --> A
G --> A
```
