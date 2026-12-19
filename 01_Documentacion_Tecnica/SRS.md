# SRS — pedidos de bebidas

| ID | Descripción | Origen | Prioridad | Aceptación | Estado |
|---|---|---|---|---|---|
| RF01 | Seleccionar americano, capuchino o chocolate | flujo de caja propuesto | Alta | cada opción crea su bebida | Implementado, pendiente de verificación |
| RF02 | Registrar cantidad | flujo de caja propuesto | Alta | acepta enteros de 1 a 99 | Implementado, pendiente de verificación |
| RF03 | Calcular importe | flujo de caja propuesto | Alta | subtotal + 16 % redondeado a centavos | Implementado, pendiente de verificación |
| RF04 | Rechazar entrada inválida | análisis técnico | Alta | muestra aviso y vuelve al menú | Implementado, pendiente de verificación |
| RN01 | Compatibilidad | entorno académico | Alta | compila con JDK 17 | Pendiente de CI |
| RN02 | Reproducibilidad | rúbrica | Alta | paquete JAR ejecutable con java -jar | Pendiente de CI |

Reglas: precios expresados en centavos; el impuesto se calcula sobre el subtotal. No se procesan pagos. No hay persistencia. Las demostraciones de patrones no equivalen a operaciones comerciales.

## Obtención y análisis
Técnica: análisis documental de la rúbrica y del código existente. Necesidad identificada: pasar de demostraciones aisladas a un flujo de pedido verificable. Dependencia: RF03 requiere RF01 y RF02. Riesgo: entradas inválidas; mitigación: validación. Conflicto: simplicidad de consola frente a persistencia; se limita el alcance a memoria.
## Caso de uso CU01
Actor: cajero. Precondición: aplicación iniciada. Flujo: elegir 28, seleccionar bebida, introducir cantidad, consultar subtotal, impuesto y total. Alternativa: opción o cantidad inválida; se informa el error y regresa al menú. Poscondición: se muestra el cálculo; no se guarda.
## Backlog
1. RF01–RF04: integrar y probar. 2. RN01–RN02: verificar en CI. 3. Validar con usuario simulado y registrar observaciones reales. 4. Documentar evidencia de entrega.
## Validación y cambios
Pendiente de revisión por la estudiante y un usuario real o simulado. Registrar fecha, observaciones, decisión y evidencia antes de marcar aceptado.
