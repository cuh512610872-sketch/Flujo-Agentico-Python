# Operación y reversión

Flujo: cambio en rama → revisión → compilación → pruebas → control negativo opcional → empaquetado JAR → artefacto.
Configuración: .github/workflows/verificar-java.yml.
Para instalar: instalar JDK 17, descargar el JAR de una ejecución exitosa y ejecutar java -jar cafeteria-java.jar.
Para revertir: conservar el artefacto anterior verificado, detener la aplicación actual y ejecutar el JAR anterior. No hay datos persistentes que migrar. Verificar el menú y registrar versión y resultado.
Pendiente: ejecución real de CI, evidencia del fallo controlado, corrección, liberación y ensayo de reversión. No se deben marcar como realizados sin enlaces verificables.
