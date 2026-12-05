# Sistema de pedidos para Cafeteria Java

Aplicacion de consola Java para practicar doce patrones de diseno dentro del dominio de una cafeteria. El menu principal coordina los casos de uso y cada patron tiene su paquete de codigo, una infografia individual y dos diagramas UML.

## Requisitos
- JDK 17 o superior.
- Visual Studio Code o un IDE compatible.
- PowerShell (Windows) o terminal.

## Compilar y ejecutar
Abre la terminal en esta carpeta:
```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.principal.Principal
```

## Compilar y ejecutar pruebas
```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java, .\src\test\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.PruebasProyecto
```
Ejecuta estas instrucciones antes de entregar y conserva la salida real de la consola. No se declara aqui que las pruebas ya hayan pasado.

## Doce apartados e infografias
| # | Patron | Caso de uso | Infografia |
|---|---|---|---|
| 1 | Singleton | Configuracion unica de cafeteria | [PDF](docs/infografias/01_singleton.pdf) |

**Singleton:** `ConfiguracionCafeteria` crea y conserva una única instancia para reutilizar la configuración general durante la ejecución de la aplicación. Esta implementación está pensada para el flujo secuencial; no sincroniza `getInstancia()`, por lo que no garantiza una única creación si varios hilos la solicitan simultáneamente.
| 2 | Factory Method | Creadores concretos de bebidas | [PDF](docs/infografias/02_factory_method.pdf) |
| 3 | Abstract Factory | Familias desayuno y merienda | [PDF](docs/infografias/03_abstract_factory.pdf) |
| 4 | Builder | Bebidas personalizadas | [PDF](docs/infografias/04_builder.pdf) |
| 5 | Prototype | Copia de productos | [PDF](docs/infografias/05_prototype.pdf) |
| 6 | Dependency Injection | Gestor recibe notificador por constructor | [PDF](docs/infografias/06_dependency_injection.pdf) |
| 7 | Static Factory Method | Metodos estaticos con nombre | [PDF](docs/infografias/07_static_factory_method.pdf) |
| 8 | Simple Factory | Seleccion centralizada de bebidas | [PDF](docs/infografias/08_simple_factory.pdf) |
| 9 | Object Pool | Pases reutilizables para pedidos | [PDF](docs/infografias/09_object_pool.pdf) |
| 10 | Lazy Initialization | Catalogo cargado al primer uso | [PDF](docs/infografias/10_lazy_initialization.pdf) |

**Lazy Initialization:** el catálogo de productos se crea la primera vez que se solicita mediante `obtenerProductos()`. Las consultas posteriores reutilizan la misma lista, evitando volver a cargarla. Esta implementación está pensada para el flujo secuencial de la aplicación; no incluye sincronización para garantizar una inicialización segura cuando varios hilos acceden al mismo tiempo.
| 11 | Multiton | Caja por sucursal | [PDF](docs/infografias/11_multiton.pdf) |

**Multiton:** se conserva una instancia de `CajaSucursal` por cada clave de sucursal. Las solicitudes posteriores con la misma clave reutilizan esa caja; las instancias permanecen en el registro mientras la clase esté cargada. El método `obtener()` está sincronizado para controlar el acceso concurrente.
| 12 | Service Locator | Registro de servicios | [PDF](docs/infografias/12_service_locator.pdf) |

## UML
En `docs/uml/` se incluyen diagramas SVG de clases y secuencia para cada uno de los doce patrones. Deben revisarse frente a las clases reales antes de usarlos como evidencia definitiva.

## Diferencias entre patrones
- Factory Method delega la creacion a subclases creadoras; Simple Factory centraliza la seleccion en una fabrica.
- Abstract Factory crea familias compatibles; Factory Method crea un producto mediante un metodo de fabrica.
- Static Factory Method ofrece metodos estaticos con nombre; Simple Factory selecciona una implementacion a partir de una opcion.
- Dependency Injection entrega dependencias desde fuera; Service Locator las busca en un registro.
- Multiton conserva una instancia por clave; Singleton conserva una instancia unica.
- Prototype copia un objeto configurado; se debe documentar si la copia es superficial o profunda.

## Estructura
```text
src/main/java/mx/cafeteria/
  singleton/ factorymethod/ abstractfactory/ builder/ prototype/
  patronesextra/ agente/ principal/
src/test/java/mx/cafeteria/PruebasProyecto.java
docs/
  flujo_agentico.md
  infografias/ (12 PDF)
  uml/ (24 SVG)
```

## Datos del proyecto
- Estudiante: Diana Carolina Pacheco Granillo
- Materia: Ingenieria de Software
- Docente: Erick Renato Vega Ceron
