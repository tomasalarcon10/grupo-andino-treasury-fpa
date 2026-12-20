# Historias de usuario

## Filiales y presupuesto

- **HU01.** Como tesorero o CFO quiero registrar y consultar filials para presupuesto por versiones, ejecución real mensual, variaciones y EBITDA consolidado.
- **HU02.** Como tesorero o CFO quiero registrar y consultar presupuestos de cada filial para presupuesto por versiones, ejecución real mensual, variaciones y EBITDA consolidado.
- **HU03.** Como tesorero o CFO quiero registrar y consultar línea de presupuestos de cada presupuesto para presupuesto por versiones, ejecución real mensual, variaciones y EBITDA consolidado.
- **HU04.** Como tesorero o CFO quiero registrar y consultar ejecución mensuals de cada lineapresupuesto para presupuesto por versiones, ejecución real mensual, variaciones y EBITDA consolidado.
- **HU05.** Como tesorero o CFO necesito que se cumpla la regla B1: un presupuesto aprobado no puede editarse; solo reemplazarse por una versión nueva.
- **HU06.** Como tesorero o CFO necesito que se cumpla la regla B2: una variación mayor al 10 % en una línea exige justificación del gerente.

## Caja a 13 semanas

- **HU07.** Como tesorero o CFO quiero registrar y consultar proyección de cajas de cada filial para cuentas bancarias, flujos semanales con probabilidad, semana crítica y préstamos entre filiales.
- **HU08.** Como tesorero o CFO quiero registrar y consultar flujo de cajas de cada proyeccioncaja para cuentas bancarias, flujos semanales con probabilidad, semana crítica y préstamos entre filiales.
- **HU09.** Como tesorero o CFO quiero registrar y consultar cuenta bancarias de cada filial para cuentas bancarias, flujos semanales con probabilidad, semana crítica y préstamos entre filiales.
- **HU10.** Como tesorero o CFO quiero registrar y consultar préstamo entre filialess de cada filial para cuentas bancarias, flujos semanales con probabilidad, semana crítica y préstamos entre filiales.
- **HU11.** Como tesorero o CFO necesito que se cumpla la regla B3: ninguna filial puede proyectar caja por debajo de su mínimo sin que se genere alerta y una propuesta de préstamo entre filiales.
- **HU12.** Como tesorero o CFO necesito que se cumpla la regla B4: un préstamo entre filiales requiere aprobación de la tesorería central.

## Pagos a proveedores

- **HU13.** Como tesorero o CFO quiero registrar y consultar proveedors para proveedores, facturas por pagar, lotes con doble aprobación y DPO.
- **HU14.** Como tesorero o CFO quiero registrar y consultar factura por pagars de cada proveedor para proveedores, facturas por pagar, lotes con doble aprobación y DPO.
- **HU15.** Como tesorero o CFO quiero registrar y consultar lote de pagos para proveedores, facturas por pagar, lotes con doble aprobación y DPO.
- **HU16.** Como tesorero o CFO quiero registrar y consultar aprobacións de cada lotepago para proveedores, facturas por pagar, lotes con doble aprobación y DPO.
- **HU17.** Como tesorero o CFO necesito que se cumpla la regla B5: un lote de más de 200 millones COP requiere dos aprobadores distintos.
- **HU18.** Como tesorero o CFO necesito que se cumpla la regla B6: una cuenta de proveedor modificada en los últimos cinco días no puede recibir pagos.
- **HU19.** Como tesorero o CFO necesito que se cumpla la regla B7: antes de registrar o cambiar la cuenta de un proveedor se verifica su titularidad.

## Deuda y covenants

- **HU20.** Como tesorero o CFO quiero registrar y consultar crédito bancarios de cada filial para créditos bancarios, plan de pagos, costo ponderado y covenants trimestrales.
- **HU21.** Como tesorero o CFO quiero registrar y consultar cuotas de cada creditobancario para créditos bancarios, plan de pagos, costo ponderado y covenants trimestrales.
- **HU22.** Como tesorero o CFO quiero registrar y consultar covenants de cada creditobancario para créditos bancarios, plan de pagos, costo ponderado y covenants trimestrales.
- **HU23.** Como tesorero o CFO quiero registrar y consultar medición trimestrals de cada covenantdeuda para créditos bancarios, plan de pagos, costo ponderado y covenants trimestrales.
- **HU24.** Como tesorero o CFO necesito que se cumpla la regla B8: un covenant a menos del 10 % de su límite genera alerta temprana.
- **HU25.** Como tesorero o CFO necesito que se cumpla la regla B9: una filial con un covenant incumplido no puede tomar deuda nueva.

## Coberturas cambiarias

- **HU26.** Como tesorero o CFO quiero registrar y consultar exposición en usds de cada filial para exposiciones en dólares, forwards, valoración diaria y ahorro frente a no cubrir.
- **HU27.** Como tesorero o CFO quiero registrar y consultar forwards de cada exposicion para exposiciones en dólares, forwards, valoración diaria y ahorro frente a no cubrir.
- **HU28.** Como tesorero o CFO quiero registrar y consultar valoración diarias de cada forward para exposiciones en dólares, forwards, valoración diaria y ahorro frente a no cubrir.
- **HU29.** Como tesorero o CFO necesito que se cumpla la regla B10: la razón de cobertura no puede superar el 100 % de la exposición (no se permite especular).
- **HU30.** Como tesorero o CFO necesito que se cumpla la regla B11: un forward no puede vencer después de su exposición asociada.
