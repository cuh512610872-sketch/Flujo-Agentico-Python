# Diagramas UML de los patrones agregados

## Diagrama de clases (vista resumida)
```mermaid
classDiagram
 class ServicioNotificaciones { <<interface>> +enviar(mensaje) }
 class ServicioConsola
 class GestorPedidos { -notificaciones : ServicioNotificaciones +confirmar(producto) }
 class FabricaEstatica { +crearCafeDelDia() +crearTeDelDia() }
 class FabricaSimple { +crear(tipo) }
 class PasePedido { +asignar(numero) +liberar() }
 class PiscinaPases { +obtener(numero) +liberar(pase) }
 class CatalogoProductos { +obtenerProductos() }
 class CajaSucursal { +obtener(sucursal) }
 class LocalizadorServicios { +registrarNotificaciones() +obtenerNotificaciones() }
 ServicioNotificaciones <|.. ServicioConsola
 ServicioNotificaciones <.. GestorPedidos : inyección
 PiscinaPases o-- PasePedido
```

## Diagrama de secuencia: pedido con notificación
```mermaid
sequenceDiagram
 actor Cliente
 participant Menu as Principal
 participant Agente as AgenteCasosDeUso
 participant Gestor as GestorPedidos
 participant Servicio as ServicioConsola
 Cliente->>Menu: elige opción 8
 Menu->>Agente: ejecutar(8)
 Agente->>Gestor: crear con ServicioConsola
 Agente->>Gestor: confirmar(Capuchino)
 Gestor->>Servicio: enviar(mensaje)
 Servicio-->>Cliente: muestra confirmación
```