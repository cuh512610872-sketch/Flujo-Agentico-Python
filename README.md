# Sistema de pedidos para Cafeteria Java

Aplicacion de consola en Java que simula pedidos y presenta doce patrones de diseno en un mismo dominio. Cada patron tiene un ejemplo en el codigo, documentacion individual y diagramas UML.

## Requisitos
- JDK 17 o superior.
- Visual Studio Code o IDE compatible.
- PowerShell en Windows.

## Compilar y ejecutar
Desde la carpeta `ProyectoCafeteriaJava`:
```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.principal.Principal
```

## Compilar y ejecutar pruebas
```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java, .\src\test\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.PruebasProyecto
```
Las pruebas deben ejecutarse localmente antes de entregar. No se declara aqui un resultado de ejecucion que no haya sido confirmado.

## Los doce apartados
| # | Patron | Ejemplo | Infografia PDF |
|---|---|---|---|
| 1 | Singleton | Configuracion unica de cafeteria | [Infografia](docs/infografias/infografia_singleton.pdf) |
| 2 | Factory Method | Creadores concretos de bebidas | [Infografia](docs/infografias/infografia_factory-method.pdf) |
| 3 | Abstract Factory | Familias desayuno y merienda | [Infografia](docs/infografias/infografia_abstract-factory.pdf) |
| 4 | Builder | Bebidas personalizadas | [Infografia](docs/infografias/infografia_builder.pdf) |
| 5 | Prototype | Copia de productos | [Infografia](docs/infografias/infografia_prototype.pdf) |
| 6 | Dependency Injection | Gestor recibe notificador por constructor | [Infografia](docs/infografias/infografia_dependency-injection.pdf) |
| 7 | Static Factory Method | Metodos estaticos con nombre | [Infografia](docs/infografias/infografia_static-factory-method.pdf) |
| 8 | Simple Factory | Seleccion centralizada de bebidas | [Infografia](docs/infografias/infografia_simple-factory.pdf) |
| 9 | Object Pool | Pases reutilizables para pedidos | [Infografia](docs/infografias/infografia_object-pool.pdf) |
| 10 | Lazy Initialization | Catalogo cargado al primer uso | [Infografia](docs/infografias/infografia_lazy-initialization.pdf) |
| 11 | Multiton | Caja por sucursal | [Infografia](docs/infografias/infografia_multiton.pdf) |
| 12 | Service Locator | Registro de servicios | [Infografia](docs/infografias/infografia_service-locator.pdf) |

## Documentacion y UML
- `docs/flujo_agentico.md`: objetivo, entradas, pasos, herramientas, archivos y validacion humana.
- `docs/infografias/`: doce infografias individuales en PDF.
- `docs/uml/`: diagramas individuales de clases y secuencia en SVG para cada patron.

## Comparaciones que deben explicarse
- Factory Method delega la creacion a subclases creadoras; Simple Factory centraliza la seleccion en una fabrica.
- Abstract Factory crea familias compatibles; Factory Method crea un producto mediante un metodo redefinido.
- Static Factory Method ofrece metodos estaticos con nombre; Simple Factory suele centralizar una seleccion por parametro.
- Dependency Injection entrega dependencias desde fuera; Service Locator las busca en un registro.
- Multiton mantiene una instancia por clave; Singleton mantiene una instancia unica.
- Prototype copia un objeto configurado; la estrategia de copia debe indicarse segun los campos mutables que existan.

## Estructura
```text
ProyectoCafeteriaJava/
  src/main/java/mx/cafeteria/
    singleton/ factorymethod/ abstractfactory/ builder/ prototype/
    patronesextra/ agente/ principal/
  src/test/java/mx/cafeteria/PruebasProyecto.java
  docs/
    flujo_agentico.md
    infografias/
    uml/
```

## Datos del proyecto
- Estudiante: Diana Carolina Pacheco Granillo
- Materia: Ingenieria de Software
- Docente: Erick Renato Vega Ceron
