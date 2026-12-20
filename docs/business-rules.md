# Reglas de negocio

| Código | Módulo | Entidad | Regla |
|---|---|---|---|
| B1 | Filiales y presupuesto | LineaPresupuesto | Un presupuesto aprobado no puede editarse; solo reemplazarse por una versión nueva. |
| B2 | Filiales y presupuesto | EjecucionMensual | Una variación mayor al 10 % en una línea exige justificación del gerente. |
| B3 | Caja a 13 semanas | FlujoCaja | Ninguna filial puede proyectar caja por debajo de su mínimo sin que se genere alerta y una propuesta de préstamo entre filiales. |
| B4 | Caja a 13 semanas | PrestamoIntercompania | Un préstamo entre filiales requiere aprobación de la tesorería central. |
| B5 | Pagos a proveedores | LotePago | Un lote de más de 200 millones COP requiere dos aprobadores distintos. |
| B6 | Pagos a proveedores | FacturaPorPagar | Una cuenta de proveedor modificada en los últimos cinco días no puede recibir pagos. |
| B7 | Pagos a proveedores | Proveedor | Antes de registrar o cambiar la cuenta de un proveedor se verifica su titularidad. |
| B8 | Deuda y covenants | MedicionCovenantDeuda | Un covenant a menos del 10 % de su límite genera alerta temprana. |
| B9 | Deuda y covenants | CreditoBancario | Una filial con un covenant incumplido no puede tomar deuda nueva. |
| B10 | Coberturas cambiarias | Forward | La razón de cobertura no puede superar el 100 % de la exposición (no se permite especular). |
| B11 | Coberturas cambiarias | Forward | Un forward no puede vencer después de su exposición asociada. |

Cada regla vive en `backend/.../service/BusinessRules.java` y lanza `BusinessException` con su código; el mensaje en español sale de `messages_es.properties`.
