# Diagramas UML del proyecto

## Diagrama de clases del caso de uso Singleton

```mermaid
classDiagram
    class Principal {
        +main(String[] args)
    }
    class AgenteCasosDeUso {
        +ejecutar(String opcion)
        +obtenerResumenConfiguracion() String
        -consultarConfiguracion()
    }
    class ConfiguracionCafeteria {
        -static ConfiguracionCafeteria instancia
        -String nombre
        -double impuesto
        -ConfiguracionCafeteria()
        +static getInstancia() ConfiguracionCafeteria
        +getNombre() String
        +getImpuesto() double
    }
    Principal --> AgenteCasosDeUso : envía opción
    AgenteCasosDeUso --> ConfiguracionCafeteria : solicita instancia única
```

## Diagrama de secuencia: consultar configuración

```mermaid
sequenceDiagram
    actor Usuario
    participant Principal
    participant Agente as AgenteCasosDeUso
    participant Singleton as ConfiguracionCafeteria
    Usuario->>Principal: Selecciona opción 6
    Principal->>Agente: ejecutar("6")
    Agente->>Agente: consultarConfiguracion()
    Agente->>Singleton: getInstancia()
    Singleton-->>Agente: instancia única
    Agente->>Singleton: getNombre() y getImpuesto()
    Singleton-->>Agente: datos de configuración
    Agente-->>Usuario: muestra nombre e impuesto
```

## Diagrama del flujo agéntico

```mermaid
flowchart TD
    A[Inicio] --> B[Mostrar menú]
    B --> C[Usuario selecciona opción]
    C --> D[Principal envía opción al agente]
    D --> E{¿Opción 6?}
    E -->|Sí| F[Agente solicita Singleton]
    F --> G[Singleton devuelve instancia única]
    G --> H[Mostrar nombre e impuesto]
    E -->|Otra opción| I[Ejecutar caso complementario]
    H --> J{¿Salir?}
    I --> J
    J -->|No| B
    J -->|Sí| K[Fin]
```
