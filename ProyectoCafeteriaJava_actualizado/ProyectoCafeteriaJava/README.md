# Sistema de pedidos para Cafetería Java

## Descripción
Aplicación de consola desarrollada en Java. La entrega se enfoca en el patrón creacional **Singleton** mediante el caso de uso "Consultar configuración de la cafetería". El usuario solicita la configuración desde el menú; el agente obtiene la instancia única y muestra el nombre de la cafetería y el impuesto configurado.

Se conservan también ejemplos de Factory Method, Abstract Factory, Builder y Prototype como funcionalidades complementarias del proyecto original.

## Objetivo del caso de uso Singleton
Comprobar que toda la aplicación consulta una sola instancia de `ConfiguracionCafeteria`. Su constructor es privado y el método `getInstancia()` crea el objeto la primera vez y devuelve esa misma instancia en las siguientes solicitudes.

## Requisitos
- Java JDK 17 o superior.
- Visual Studio Code o cualquier editor compatible con Java.
- PowerShell en Windows para utilizar los comandos de esta sección.

## Ejecución en Windows (PowerShell)
Ejecuta los comandos desde la carpeta que contiene `pom.xml` y `src`:

```powershell
New-Item -ItemType Directory -Force -Path salida
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.principal.Principal
```

En el menú, selecciona la opción **6. Consultar configuración Singleton** para ejecutar el caso de uso principal de esta entrega.

## Pruebas en Windows (PowerShell)
```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java, .\src\test\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.PruebasProyecto
```

Las pruebas verifican que Singleton entregue la misma instancia, que sus datos sean correctos y que el agente pueda consultar la configuración. También se comprueban los cuatro patrones complementarios.

## Estructura de archivos
```text
ProyectoCafeteriaJava/
├── src/
│   ├── main/java/mx/cafeteria/
│   │   ├── singleton/       # Configuración única (patrón principal)
│   │   ├── agente/          # Coordina los casos de uso
│   │   ├── principal/       # Menú y punto de entrada
│   │   ├── factorymethod/   # Creación de bebidas (complementario)
│   │   ├── abstractfactory/ # Familias de combos (complementario)
│   │   ├── builder/         # Bebidas personalizadas (complementario)
│   │   └── prototype/       # Copia de productos (complementario)
│   └── test/java/mx/cafeteria/
│       └── PruebasProyecto.java
├── documentacion/
│   ├── diagramas/           # Diagramas UML de clases y flujo
│   ├── infografias/         # Infografía conceptual de Singleton
│   └── descripcion_patrones.md
├── pom.xml
├── README.md
├── DATOS_ENTREGA.txt
└── RESULTADO_PRUEBAS.txt
```

## Flujo agéntico del caso de uso
1. El usuario selecciona la opción 6 en el menú.
2. `Principal` envía la opción a `AgenteCasosDeUso`.
3. El agente identifica el caso de uso y solicita `ConfiguracionCafeteria.getInstancia()`.
4. Singleton devuelve la instancia única con sus datos.
5. El agente presenta el nombre y el impuesto en la consola.

En este proyecto, el agente es un coordinador programado mediante reglas y selección de opciones; no es un agente autónomo basado en inteligencia artificial.

## Patrón principal y caso de uso
| Elemento | Implementación |
|---|---|
| Patrón | Singleton |
| Clase | `ConfiguracionCafeteria` |
| Caso de uso | Consultar configuración de la cafetería |
| Coordinador | `AgenteCasosDeUso` |
| Opción del menú | 6 |
| Datos mostrados | Nombre e impuesto del 16 % |

## Documentación adicional
- `documentacion/diagramas/diagrama_clases.md`: diagrama UML de clases y flujo del caso de uso.
- `documentacion/descripcion_patrones.md`: explicación del patrón principal y los patrones complementarios.
- `documentacion/infografias/infografia_patrones_creacionales.svg`: infografía conceptual de Singleton.

## Datos del estudiante
- Nombre: Diana Carolina Pacheco Granillo
- Materia: Ingeniería de software
- Docente: Erick Renato Vega Ceron
- Fecha: 1 de diciembre de 2026
