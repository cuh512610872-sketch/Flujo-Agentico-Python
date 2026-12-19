# Riesgos e indicadores

| Riesgo | Probabilidad | Impacto | Mitigación |
|---|---|---|---|
| Entrada inválida | Alta | Medio | Validación de opciones y cantidades |
| Error en cálculo | Media | Alto | Centavos y pruebas de límites |
| Pérdida de pedidos | Alta | Alto | Informar que no hay persistencia |
| Diferencia de versiones Java | Media | Medio | CI con JDK 17 |
| Falta de evidencia | Media | Alto | Registrar enlaces y capturas reales |

## Indicadores
Cobertura de requisitos = requisitos con prueba / requisitos totales × 100.
Tasa de aprobación = pruebas aprobadas / pruebas ejecutadas × 100.
No se declara un porcentaje hasta revisar los resultados de la ejecución final.
