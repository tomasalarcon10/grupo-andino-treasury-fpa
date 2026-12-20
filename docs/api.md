# API REST

Base: `http://localhost:8080/api`. Errores en JSON: `{fecha, estado, codigo, mensaje}` (422 regla de negocio, 404 no encontrado, 409 versión o integridad).

| Recurso | Endpoints |
|---|---|
| `filiales` | `GET /filiales[?parentId=]`, `GET /filiales/{id}`, `GET /filiales/{id}/calc`, `GET /filiales/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `presupuestos` | `GET /presupuestos[?parentId=]`, `GET /presupuestos/{id}`, `GET /presupuestos/{id}/calc`, `GET /presupuestos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `lineas-presupuesto` | `GET /lineas-presupuesto[?parentId=]`, `GET /lineas-presupuesto/{id}`, `GET /lineas-presupuesto/{id}/calc`, `GET /lineas-presupuesto/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `ejecuciones` | `GET /ejecuciones[?parentId=]`, `GET /ejecuciones/{id}`, `GET /ejecuciones/{id}/calc`, `GET /ejecuciones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `proyecciones` | `GET /proyecciones[?parentId=]`, `GET /proyecciones/{id}`, `GET /proyecciones/{id}/calc`, `GET /proyecciones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `flujos-caja` | `GET /flujos-caja[?parentId=]`, `GET /flujos-caja/{id}`, `GET /flujos-caja/{id}/calc`, `GET /flujos-caja/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `cuentas-bancarias` | `GET /cuentas-bancarias[?parentId=]`, `GET /cuentas-bancarias/{id}`, `GET /cuentas-bancarias/{id}/calc`, `GET /cuentas-bancarias/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `prestamos-intercompania` | `GET /prestamos-intercompania[?parentId=]`, `GET /prestamos-intercompania/{id}`, `GET /prestamos-intercompania/{id}/calc`, `GET /prestamos-intercompania/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `proveedores` | `GET /proveedores[?parentId=]`, `GET /proveedores/{id}`, `GET /proveedores/{id}/calc`, `GET /proveedores/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `facturas-por-pagar` | `GET /facturas-por-pagar[?parentId=]`, `GET /facturas-por-pagar/{id}`, `GET /facturas-por-pagar/{id}/calc`, `GET /facturas-por-pagar/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `lotes-pago` | `GET /lotes-pago[?parentId=]`, `GET /lotes-pago/{id}`, `GET /lotes-pago/{id}/calc`, `GET /lotes-pago/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `aprobaciones` | `GET /aprobaciones[?parentId=]`, `GET /aprobaciones/{id}`, `GET /aprobaciones/{id}/calc`, `GET /aprobaciones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `creditos-bancarios` | `GET /creditos-bancarios[?parentId=]`, `GET /creditos-bancarios/{id}`, `GET /creditos-bancarios/{id}/calc`, `GET /creditos-bancarios/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `cuotas-deuda` | `GET /cuotas-deuda[?parentId=]`, `GET /cuotas-deuda/{id}`, `GET /cuotas-deuda/{id}/calc`, `GET /cuotas-deuda/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `covenants` | `GET /covenants[?parentId=]`, `GET /covenants/{id}`, `GET /covenants/{id}/calc`, `GET /covenants/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `mediciones` | `GET /mediciones[?parentId=]`, `GET /mediciones/{id}`, `GET /mediciones/{id}/calc`, `GET /mediciones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `exposiciones` | `GET /exposiciones[?parentId=]`, `GET /exposiciones/{id}`, `GET /exposiciones/{id}/calc`, `GET /exposiciones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `forwards` | `GET /forwards[?parentId=]`, `GET /forwards/{id}`, `GET /forwards/{id}/calc`, `GET /forwards/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `valoraciones-forward` | `GET /valoraciones-forward[?parentId=]`, `GET /valoraciones-forward/{id}`, `GET /valoraciones-forward/{id}/calc`, `GET /valoraciones-forward/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| externo | `GET /externo/tasas/{fecha}`: official TRM and IBR of the day (simulado) |
| externo | `GET /externo/titularidad/{nitCuenta}`: bank-account ownership check (NIT:account) (simulado) |
| auditoría | `GET /auditoria`: últimas 100 operaciones |
