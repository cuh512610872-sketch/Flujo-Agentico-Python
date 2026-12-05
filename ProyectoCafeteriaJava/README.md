# Sistema de pedidos para Cafetería Java

Aplicación de consola en Java que utiliza doce patrones de diseño dentro del contexto de una cafetería. El menú principal permite ejecutar ejemplos de cada patrón. El proyecto incluye código fuente, pruebas, documentación, doce infografías y diagramas UML de clases y secuencia.

## Requisitos
- JDK 17 o superior.
- Visual Studio Code o cualquier IDE compatible con Java.
- PowerShell en Windows o una terminal compatible.

## Compilar y ejecutar
Abre la terminal dentro de la carpeta `ProyectoCafeteriaJava` y ejecuta:

```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.principal.Principal
```

## Compilar y ejecutar las pruebas
Desde la misma carpeta, ejecuta:

```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java, .\src\test\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.PruebasProyecto
```

Las pruebas revisan los comportamientos principales de los patrones. Antes de entregar, ejecuta los comandos en tu equipo y comprueba la salida que aparece en la consola.

## Patrones implementados

| # | Patrón | Ejemplo dentro de la cafetería | Infografía |
|---|---|---|---|
| 1 | Singleton | Una configuración general de la cafetería. | [PDF](docs/infografias/01_singleton.pdf) |
| 2 | Factory Method | Creadores concretos que producen diferentes bebidas. | [PDF](docs/infografias/02_factory_method.pdf) |
| 3 | Abstract Factory | Familias de productos para desayuno y merienda. | [PDF](docs/infografias/03_abstract_factory.pdf) |
| 4 | Builder | Construcción de bebidas personalizadas con datos requeridos y extras opcionales. | [PDF](docs/infografias/04_builder.pdf) |
| 5 | Prototype | Copia de productos del menú para modificar la copia. | [PDF](docs/infografias/05_prototype.pdf) |
| 6 | Dependency Injection | Un gestor recibe el servicio de notificaciones desde fuera mediante su constructor. | [PDF](docs/infografias/06_dependency_injection.pdf) |
| 7 | Static Factory Method | Métodos estáticos con nombre para crear las opciones de café y té del día. | [PDF](docs/infografias/07_static_factory_method.pdf) |
| 8 | Simple Factory | Una fábrica central selecciona qué tipo de bebida crear según la opción recibida. | [PDF](docs/infografias/08_simple_factory.pdf) |
| 9 | Object Pool | Pases reutilizables para atender pedidos; si no hay uno libre, la solicitud devuelve `null`. | [PDF](docs/infografias/09_object_pool.pdf) |
| 10 | Lazy Initialization | El catálogo se crea cuando se consulta por primera vez y después reutiliza la lista. | [PDF](docs/infografias/10_lazy_initialization.pdf) |
| 11 | Multiton | Se conserva una instancia de caja por cada sucursal. | [PDF](docs/infografias/11_multiton.pdf) |
| 12 | Service Locator | Los servicios se registran y se recuperan mediante una clave. | [PDF](docs/infografias/12_service_locator.pdf) |

## Consideraciones de implementación

- **Singleton:** `ConfiguracionCafeteria` conserva una instancia para reutilizar la configuración. `getInstancia()` no está sincronizado; el ejemplo está pensado para el flujo secuencial y no garantiza una única creación ante solicitudes simultáneas de varios hilos.
- **Builder:** `tipo`, `tamano` y `leche` son datos requeridos. `extra` es opcional y utiliza `"Sin extra"` cuando no se especifica. `construir()` rechaza una configuración incompleta.
- **Prototype:** el producto de ejemplo copia sus datos de nombre y precio. Como esos campos son valores simples y una cadena inmutable, la copia actual no requiere duplicar objetos internos.
- **Object Pool:** la capacidad se define al crear la piscina. Si todos los pases están ocupados, `obtener()` devuelve `null`; un pase puede liberarse para volver a utilizarse.
- **Lazy Initialization:** el catálogo se crea en la primera llamada a `obtenerProductos()` y las llamadas posteriores reciben la misma lista. No se sincroniza la inicialización concurrente.
- **Multiton:** `CajaSucursal` conserva una instancia por clave. El método `obtener()` está sincronizado y rechaza claves nulas o vacías.
- **Service Locator:** los servicios se registran con una clave y se recuperan por ella. Si la clave no existe, se produce una excepción controlada (`IllegalStateException`).

## Diferencias entre patrones

- **Factory Method** delega la creación del producto a creadores concretos; **Simple Factory** concentra la selección de la clase en una fábrica.
- **Abstract Factory** crea familias de productos relacionados; **Factory Method** se enfoca en la creación de un producto mediante un método que implementan los creadores.
- **Static Factory Method** utiliza métodos estáticos con nombres descriptivos; **Simple Factory** selecciona una implementación según una opción.
- **Dependency Injection** recibe la dependencia desde fuera; **Service Locator** la busca dentro de un registro. La inyección de dependencias hace más visible qué necesita una clase.
- **Singleton** conserva una instancia única; **Multiton** conserva una instancia por cada clave.
- **Prototype** crea un objeto nuevo copiando uno existente; en este proyecto la copia es superficial y los campos utilizados no contienen objetos mutables internos.

## Estructura del proyecto

```text
ProyectoCafeteriaJava/
├── src/
│   ├── main/java/mx/cafeteria/
│   │   ├── singleton/
│   │   ├── factorymethod/
│   │   ├── abstractfactory/
│   │   ├── builder/
│   │   ├── prototype/
│   │   ├── patronesextra/
│   │   ├── agente/
│   │   └── principal/
│   └── test/java/mx/cafeteria/PruebasProyecto.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografias/ (12 archivos PDF)
│   └── uml/ (24 diagramas SVG)
├── pom.xml
└── README.md
```

## Datos del proyecto
- Estudiante: Diana Carolina Pacheco Granillo
- Materia: Ingeniería de Software
- Docente: Erick Renato Vega Ceron
