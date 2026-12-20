# Diagrama de clases

```mermaid
classDiagram
  class Filial {
    String nombre
    String nit
    String logo
    String sector
    String monedaFuncional
    String gerenteFinanciero
    BigDecimal cajaMinima
  }
  class Presupuesto {
    Integer anio
    Integer numeroVersion
    String estado
    String notas
  }
  class LineaPresupuesto {
    String cuenta
    String tipo
    String centroCosto
    BigDecimal valorMensual
  }
  class EjecucionMensual {
    Integer mes
    BigDecimal valorReal
    String justificacion
  }
  class ProyeccionCaja {
    LocalDate semanaInicio
    Boolean alerta
    String observacion
  }
  class FlujoCaja {
    String tipo
    Integer semana
    BigDecimal valor
    BigDecimal probabilidad
  }
  class CuentaBancaria {
    String banco
    String numero
    String moneda
    BigDecimal saldo
    String logoBanco
  }
  class PrestamoIntercompania {
    String filialOtorgante
    BigDecimal monto
    LocalDate fecha
    BigDecimal tasa
    Boolean aprobadoTesoreria
    String estado
  }
  class Proveedor {
    String razonSocial
    String nit
    String logo
    String banco
    String cuentaBancaria
    LocalDate fechaCambioCuenta
    Integer condicionPagoDias
    String calificacion
  }
  class FacturaPorPagar {
    String numero
    String filial
    LocalDate fecha
    BigDecimal valor
    LocalDate vencimiento
    LocalDate fechaPago
    String estado
    String lote
  }
  class LotePago {
    String codigo
    LocalDate fecha
    BigDecimal valorTotal
    String estado
    String soporte
  }
  class AprobacionLote {
    String aprobador
    LocalDateTime fecha
    String decision
  }
  class CreditoBancario {
    String entidad
    BigDecimal monto
    String tipoTasa
    BigDecimal spread
    BigDecimal tasaFija
    Integer plazoMeses
    String amortizacion
    String soporte
  }
  class CuotaDeuda {
    Integer numero
    LocalDate fecha
    BigDecimal capital
    BigDecimal interes
    String estado
  }
  class CovenantDeuda {
    String indicador
    BigDecimal limite
    String tipoLimite
  }
  class MedicionCovenantDeuda {
    String trimestre
    BigDecimal valor
    Boolean cumple
    Boolean alertaTemprana
  }
  class Exposicion {
    String descripcion
    String proveedorExterior
    BigDecimal valorUsd
    LocalDate fechaPago
    String estado
  }
  class Forward {
    String banco
    BigDecimal nominalUsd
    BigDecimal tasaPactada
    LocalDate fechaVencimiento
    String estado
    String logoBanco
  }
  class ValoracionForward {
    LocalDate fecha
    BigDecimal trm
    BigDecimal valorMercado
  }
  Filial "1" --> "*" Presupuesto
  Presupuesto "1" --> "*" LineaPresupuesto
  LineaPresupuesto "1" --> "*" EjecucionMensual
  Filial "1" --> "*" ProyeccionCaja
  ProyeccionCaja "1" --> "*" FlujoCaja
  Filial "1" --> "*" CuentaBancaria
  Filial "1" --> "*" PrestamoIntercompania
  Proveedor "1" --> "*" FacturaPorPagar
  LotePago "1" --> "*" AprobacionLote
  Filial "1" --> "*" CreditoBancario
  CreditoBancario "1" --> "*" CuotaDeuda
  CreditoBancario "1" --> "*" CovenantDeuda
  CovenantDeuda "1" --> "*" MedicionCovenantDeuda
  Filial "1" --> "*" Exposicion
  Exposicion "1" --> "*" Forward
  Forward "1" --> "*" ValoracionForward
```
