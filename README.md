# Sistema de pedidos para Cafetería Java

Proyecto individual de Ingeniería de Software. Aplicación de consola Java con registro y cálculo de pedidos de bebidas. Los ejemplos anteriores de patrones se conservan como demostraciones académicas.

## Ejecución
Requiere JDK 17 o superior. Desde ProyectoCafeteriaJava en PowerShell:

```powershell
javac -encoding UTF-8 -d salida (Get-ChildItem -Path .\src\main\java, .\src\test\java -Recurse -Filter *.java | ForEach-Object FullName)
java -cp salida mx.cafeteria.principal.Principal
java -cp salida mx.cafeteria.PruebasProyecto
java -cp salida mx.cafeteria.PruebasPedido
```

Elegir 28 para registrar una bebida y calcular el total; 0 para salir. Los pedidos no se guardan. El flujo automatizado genera un JAR descargable como artefacto de Actions; ejecutarlo con java -jar cafeteria-java.jar después de verificar una ejecución exitosa.

## Índice de entrega (versión candidata)
- [Documento integrador PDF](01_Documentacion_Tecnica/Documento_integrador.pdf)
- [Manual de usuario PDF](03_Manual_Usuario/Manual_usuario.pdf)
- [Matriz de calidad Excel](04_Calidad/Matriz_calidad.xlsx)
- [Diagramas UML](01_Documentacion_Tecnica/Diagramas.md)
- [Documentación técnica](01_Documentacion_Tecnica/Documento_integrador.md)
- [SRS y casos de uso](01_Documentacion_Tecnica/SRS.md)
- [Diseño](01_Documentacion_Tecnica/SDD.md)
- [Operación y reversión](02_Gestion_CI_CD/Plan_operacion.md)
- [Código, UML e infografías anteriores](ProyectoCafeteriaJava/README.md)
- [Colaboración técnica pendiente](07_Colaboracion_Tecnica/README.md)
- [CI/CD](.github/workflows/verificar-java.yml)

Pendientes de entrega: capturas reales del manual, validación de documentos y Excel, video real, colaboración verificable, evidencias de fallo y reversión, y release. No presentar como terminado hasta completar y verificar estos elementos.

## Uso de IA
Se utilizó IA como apoyo para código y documentación. La estudiante debe revisar y comprender los resultados y registrar las evidencias reales.
