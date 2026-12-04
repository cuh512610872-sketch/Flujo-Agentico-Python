# Sistema de pedidos para Cafetería Java

Aplicación de consola en Java para simular pedidos y demostrar doce patrones de diseño. El menú permite probar cada patrón con ejemplos sencillos.

## Requisitos
- Java JDK 17 o superior.
- Visual Studio Code u otro IDE compatible.

## Compilar y ejecutar (PowerShell)
```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.principal.Principal
```

## Ejecutar pruebas
```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java, .\src\test\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.PruebasProyecto
```

## Patrones incluidos
| N.º | Patrón | Ejemplo en la cafetería |
|---|---|---|
| 1 | Singleton | Una configuración general de cafetería. |
| 2 | Factory Method | Fábricas para americano, capuchino y chocolate. |
| 3 | Abstract Factory | Familias de productos para desayuno y merienda. |
| 4 | Builder | Bebida personalizada paso a paso. |
| 5 | Prototype | Copia de un producto del menú. |
| 6 | Dependency Injection | Gestor de pedidos recibe el servicio de notificaciones por constructor. |
| 7 | Static Factory Method | Métodos estáticos crean el café o té del día. |
| 8 | Simple Factory | Una fábrica selecciona bebidas por tipo. |
| 9 | Object Pool | Reutilización de pases para pedidos. |
| 10 | Lazy Initialization | El catálogo se crea al solicitarlo por primera vez. |
| 11 | Multiton | Una caja compartida por cada sucursal. |
| 12 | Service Locator | Registro y localización del servicio de notificaciones. |

## Opciones del menú
Las opciones 1 a 7 ejecutan los patrones que ya tenía el proyecto. Las opciones 8 a 14 muestran los siete patrones agregados. La opción 0 termina el programa.

## Flujo agéntico
`Principal` recibe la opción y la entrega a `AgenteCasosDeUso`. El agente selecciona el caso de uso, invoca la clase del patrón correspondiente y muestra el resultado. El detalle se documenta en `documentacion/flujo_agentico.md`.

## Estructura
```text
src/main/java/mx/cafeteria/
  singleton/ factorymethod/ abstractfactory/ builder/ prototype/
  agente/ principal/ patronesextra/
src/test/java/mx/cafeteria/PruebasProyecto.java
documentacion/
  flujo_agentico.md
  uml/
  infografias/
```

## Datos
- Estudiante: Diana Carolina Pacheco Granillo.
- Materia: Ingeniería de Software.
- Docente: Erick Renato Vega Ceron.