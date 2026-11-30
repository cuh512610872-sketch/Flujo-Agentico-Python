# Sistema de pedidos para Cafetería Java

## Descripción
Aplicación de consola en Java que simula pedidos sencillos y demuestra los cinco patrones creacionales.

## Requisitos
Java JDK 17 o superior. Se puede abrir como proyecto Maven en un IDE compatible.

## Ejecución
Desde la carpeta raíz, compila:
```bash
javac -encoding UTF-8 -d salida $(find src/main/java -name "*.java")
```
Ejecuta:
```bash
java -cp salida mx.cafeteria.principal.Principal
```

## Pruebas
```bash
javac -encoding UTF-8 -d salida $(find src/main/java src/test/java -name "*.java")
java -cp salida mx.cafeteria.PruebasProyecto
```

## Estructura
- `src/main/java/mx/cafeteria/singleton`: configuración única.
- `factorymethod`: creación de bebidas.
- `abstractfactory`: familias de combos.
- `builder`: bebidas personalizadas.
- `prototype`: copia de productos.
- `agente`: coordinación de casos de uso.
- `principal`: menú y punto de entrada.
- `src/test`: pruebas de los patrones.
- `documentacion/diagramas`: diagramas UML.
- `documentacion/infografias`: infografía conceptual.
- `documentacion/descripcion_patrones.md`: explicación de cada patrón.

## Patrones aplicados
| Patrón | Uso |
|---|---|
| Singleton | Configuración única |
| Factory Method | Bebidas |
| Abstract Factory | Combos de desayuno y merienda |
| Builder | Personalización |
| Prototype | Copia de productos |

## Datos para completar
Nombre del estudiante: Diana Carolina Pacheco Granillo
Materia: Ingeniería de software
Docente: Erick Renato Vega Ceron
Fecha: 29 de noviembre de 2026
