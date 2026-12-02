
# Sistema de pedidos para Cafetería Java

## Descripción del proyecto

Este proyecto consiste en una aplicación de consola desarrollada en Java que simula un sistema sencillo de pedidos para una cafetería.

Su objetivo es poner en práctica los cinco patrones de diseño creacionales: Singleton, Factory Method, Abstract Factory, Builder y Prototype.

El patrón principal de esta actividad es Factory Method, utilizado para crear diferentes tipos de bebidas mediante fábricas concretas.

## Objetivo

Implementar un flujo agéntico que permita identificar y ejecutar diferentes casos de uso de una cafetería, utilizando patrones de diseño creacionales.

## Requisitos

- Java JDK 17 o superior.
- Visual Studio Code u otro entorno compatible con Java.
- Consola de comandos o PowerShell.

## Ejecución del proyecto

Abre PowerShell desde la carpeta principal del proyecto.

### 1. Compilar el programa

```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java -Recurse -Filter *.java | ForEach-Object FullName)
```

### 2. Ejecutar el programa

```powershell
java -cp salida mx.cafeteria.principal.Principal
```

## Opciones del menú

El sistema permite realizar las siguientes acciones:

1. Crear café americano.
2. Crear capuchino.
3. Crear chocolate caliente.
4. Crear combo desayuno.
5. Crear combo merienda.
6. Personalizar una bebida.
7. Copiar un producto.
0. Salir del programa.

## Patrones de diseño aplicados

| Patrón | Aplicación en el proyecto |
|---|---|
| Singleton | Mantiene una configuración única de la cafetería. |
| Factory Method | Crea café americano, capuchino y chocolate caliente. |
| Abstract Factory | Crea familias de productos para desayuno y merienda. |
| Builder | Construye bebidas personalizadas paso a paso. |
| Prototype | Permite copiar productos y modificar sus copias. |

## Flujo agéntico

La clase `Principal` muestra el menú y recibe la opción del usuario.

Después, `AgenteCasosDeUso` identifica la opción seleccionada y coordina la ejecución del patrón correspondiente.

De esta manera, el sistema organiza los casos de uso de la cafetería.

## Pruebas

El proyecto incluye una clase llamada `PruebasProyecto.java`, que comprueba el funcionamiento de los cinco patrones.

### Compilar las pruebas

```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java, .\src\test\java -Recurse -Filter *.java | ForEach-Object FullName)
```

### Ejecutar las pruebas

```powershell
java -cp salida mx.cafeteria.PruebasProyecto
```

Las pruebas verifican:

- Singleton.
- Factory Method.
- Abstract Factory.
- Builder.
- Prototype.

## Estructura de archivos

```text
ProyectoCafeteriaJava/
│
├── src/
│   ├── main/java/mx/cafeteria/
│   │   ├── singleton/
│   │   ├── factorymethod/
│   │   ├── abstractfactory/
│   │   ├── builder/
│   │   ├── prototype/
│   │   ├── agente/
│   │   └── principal/
│   │
│   └── test/java/mx/cafeteria/
│
├── documentacion/
│   ├── diagramas/
│   │   └── diagrama_clases.md
│   ├── infografias/
│   │   └── infografia_patrones_creacionales.svg
│   └── descripcion_patrones.md
│
├── README.md
└── pom.xml
```

### Descripción de las carpetas

- `singleton`: configuración general de la cafetería.
- `factorymethod`: creación de bebidas mediante fábricas.
- `abstractfactory`: creación de combos.
- `builder`: construcción de bebidas personalizadas.
- `prototype`: copia de productos.
- `agente`: coordinación de los casos de uso.
- `principal`: menú principal del programa.
- `test`: pruebas para comprobar los patrones.
- `documentacion/diagramas`: diagramas UML.
- `documentacion/infografias`: infografía conceptual.
- `descripcion_patrones.md`: explicación de los patrones utilizados.

## Datos del proyecto

- **Estudiante:** Diana Carolina Pacheco Granillo.
- **Materia:** Ingeniería de software.
- **Docente:** Erick Renato Vega Ceron.
- **Fecha:** 29 de noviembre de 2026.
