# Sistema de pedidos para Cafetería Java — versión candidata

## Visión y contexto
Problema: registrar bebidas y calcular el cobro manualmente puede producir errores. La propuesta es una aplicación de consola que crea bebidas mediante fábricas y calcula un pedido de una bebida con impuesto del 16 %.
Objetivo general: facilitar el cálculo verificable de pedidos de bebidas. Objetivos específicos: seleccionar una bebida, validar cantidades, calcular subtotal e impuesto y mostrar el total.
Usuarios: personal de caja; docente y estudiante como interesados académicos.
Alcance: pedido de una bebida por operación, 1 a 99 unidades, catálogo de tres bebidas. No incluye pagos, inventario, cuentas, base de datos ni almacenamiento permanente. Restricción: ejecución local con Java 17 o superior.
Viabilidad: JDK gratuito y ejecución local sin servidor ni dependencias externas; el costo es el equipo disponible. La limitación principal es la ausencia de persistencia.
Metodología: iterativa e incremental. Se conserva el proyecto anterior y se incorpora el registro de pedidos en una rama separada. La evidencia son los commits y las ejecuciones reales de CI; consultar el historial de entrega-final.
Tecnología: Java 17 por portabilidad y orientación a objetos; GitHub para control de versiones y Actions para automatización.
Plan: 1 revisar requisitos; 2 integrar pedidos; 3 ejecutar pruebas; 4 revisar y liberar. Fechas y aceptación pendientes de confirmar con la estudiante.

## Requisitos
Consultar [SRS](SRS.md). La validación con usuarios y la colaboración externa requieren evidencia real; no se consideran realizadas por redactar este documento.

## Diseño
Aplicación de consola: Principal recibe entradas, RegistroPedido coordina la selección y Pedido calcula importes. Las fábricas de bebidas crean productos concretos mediante el contrato CreadorBebidas. Los ejemplos anteriores de patrones siguen disponibles como demostraciones académicas; no todos forman parte del flujo de cobro. Ver [diseño](SDD.md).

## Calidad y operación
Ejecutar las pruebas indicadas en el README. La aplicación no almacena pedidos: al cerrar se pierden los datos. Para volver a una versión anterior, ejecutar el artefacto de la versión previa verificada. La publicación y el rollback deben comprobarse en CI antes de declararlos completados.

## Conclusiones
La separación del cálculo y la entrada facilita las pruebas. El sistema requiere persistencia y autenticación antes de usarse como sistema comercial real.

## Uso de IA
Se utilizó IA como apoyo para organizar la documentación y proponer código. La estudiante debe revisar, ejecutar y comprender los cambios antes de la entrega.
