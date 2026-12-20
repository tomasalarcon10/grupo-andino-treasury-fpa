package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.exception.BusinessException;
import co.grupoandino.tesoreria.model.*;
import co.grupoandino.tesoreria.repository.*;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

/** Business rules B1..Bn (see docs/business-rules.md) and calculated values of every entity. */
@Component
public class BusinessRules {
    static final BigDecimal CERO = BigDecimal.ZERO;
    private final FilialRepository filialRepo;
    private final PresupuestoRepository presupuestoRepo;
    private final LineaPresupuestoRepository lineaPresupuestoRepo;
    private final EjecucionMensualRepository ejecucionMensualRepo;
    private final ProyeccionCajaRepository proyeccionCajaRepo;
    private final FlujoCajaRepository flujoCajaRepo;
    private final CuentaBancariaRepository cuentaBancariaRepo;
    private final PrestamoIntercompaniaRepository prestamoIntercompaniaRepo;
    private final ProveedorRepository proveedorRepo;
    private final FacturaPorPagarRepository facturaPorPagarRepo;
    private final LotePagoRepository lotePagoRepo;
    private final AprobacionLoteRepository aprobacionLoteRepo;
    private final CreditoBancarioRepository creditoBancarioRepo;
    private final CuotaDeudaRepository cuotaDeudaRepo;
    private final CovenantDeudaRepository covenantDeudaRepo;
    private final MedicionCovenantDeudaRepository medicionCovenantDeudaRepo;
    private final ExposicionRepository exposicionRepo;
    private final ForwardRepository forwardRepo;
    private final ValoracionForwardRepository valoracionForwardRepo;
    private final ExternalServices ext;

    public BusinessRules(FilialRepository filialRepo, PresupuestoRepository presupuestoRepo, LineaPresupuestoRepository lineaPresupuestoRepo, EjecucionMensualRepository ejecucionMensualRepo, ProyeccionCajaRepository proyeccionCajaRepo, FlujoCajaRepository flujoCajaRepo, CuentaBancariaRepository cuentaBancariaRepo, PrestamoIntercompaniaRepository prestamoIntercompaniaRepo, ProveedorRepository proveedorRepo, FacturaPorPagarRepository facturaPorPagarRepo, LotePagoRepository lotePagoRepo, AprobacionLoteRepository aprobacionLoteRepo, CreditoBancarioRepository creditoBancarioRepo, CuotaDeudaRepository cuotaDeudaRepo, CovenantDeudaRepository covenantDeudaRepo, MedicionCovenantDeudaRepository medicionCovenantDeudaRepo, ExposicionRepository exposicionRepo, ForwardRepository forwardRepo, ValoracionForwardRepository valoracionForwardRepo, ExternalServices ext) {
        this.filialRepo = filialRepo;
        this.presupuestoRepo = presupuestoRepo;
        this.lineaPresupuestoRepo = lineaPresupuestoRepo;
        this.ejecucionMensualRepo = ejecucionMensualRepo;
        this.proyeccionCajaRepo = proyeccionCajaRepo;
        this.flujoCajaRepo = flujoCajaRepo;
        this.cuentaBancariaRepo = cuentaBancariaRepo;
        this.prestamoIntercompaniaRepo = prestamoIntercompaniaRepo;
        this.proveedorRepo = proveedorRepo;
        this.facturaPorPagarRepo = facturaPorPagarRepo;
        this.lotePagoRepo = lotePagoRepo;
        this.aprobacionLoteRepo = aprobacionLoteRepo;
        this.creditoBancarioRepo = creditoBancarioRepo;
        this.cuotaDeudaRepo = cuotaDeudaRepo;
        this.covenantDeudaRepo = covenantDeudaRepo;
        this.medicionCovenantDeudaRepo = medicionCovenantDeudaRepo;
        this.exposicionRepo = exposicionRepo;
        this.forwardRepo = forwardRepo;
        this.valoracionForwardRepo = valoracionForwardRepo;
        this.ext = ext;
    }

    static BigDecimal nz(BigDecimal v) { return v == null ? CERO : v; }
    static BigDecimal pct(BigDecimal a, BigDecimal b) { return b == null || b.signum() == 0 ? CERO : nz(a).multiply(BigDecimal.valueOf(100)).divide(b, 2, RoundingMode.HALF_UP); }
    static void regla(boolean violada, String codigo) { if (violada) throw new BusinessException(codigo); }
    static BigDecimal signo(FlujoCaja f) {
        BigDecimal v = nz(f.getValor()).multiply(f.getProbabilidad() == null ? BigDecimal.ONE : f.getProbabilidad());
        return "cobro de cliente".equals(f.getTipo()) ? v : v.negate();
    }

    /** Week-by-week projected cash (index 0 = opening balance, 1..13 = end of each week). */
    BigDecimal[] proyectar(ProyeccionCaja p, FlujoCaja extra) {
        BigDecimal[] s = new BigDecimal[14];
        BigDecimal inicial = cuentaBancariaRepo.findByFilialId(p.getFilial().getId()).stream().filter(c -> "COP".equals(c.getMoneda())).map(c -> nz(c.getSaldo())).reduce(CERO, BigDecimal::add);
        s[0] = inicial;
        List<FlujoCaja> flujos = new ArrayList<>(flujoCajaRepo.findByProyeccionCajaId(p.getId() == null ? -1L : p.getId()));
        if (extra != null) flujos.add(extra);
        for (int w = 1; w <= 13; w++) {
            final int sem = w;
            s[w] = s[w - 1].add(flujos.stream().filter(f -> f.getSemana() != null && f.getSemana() == sem).map(BusinessRules::signo).reduce(CERO, BigDecimal::add));
        }
        return s;
    }

    BigDecimal tasaVigente(CreditoBancario c) {
        if ("fija".equals(c.getTipoTasa())) return nz(c.getTasaFija());
        BigDecimal ibr = new BigDecimal(ext.tasasDia(LocalDate.now().toString()).get("ibr").toString());
        return ibr.add(nz(c.getSpread()));
    }

    public void onFilial(Filial e, boolean nuevo) {

    }
    public void onPresupuesto(Presupuesto e, boolean nuevo) {

    }
    public void onLineaPresupuesto(LineaPresupuesto e, boolean nuevo) {
        // B1: Un presupuesto aprobado no puede editarse; solo reemplazarse por una versión nueva.
        {
            regla("aprobado".equals(e.getPresupuesto().getEstado()), "B1");
        }
    }
    public void onEjecucionMensual(EjecucionMensual e, boolean nuevo) {
        // B2: Una variación mayor al 10 % en una línea exige justificación del gerente.
        {
            BigDecimal plan = nz(e.getLineaPresupuesto().getValorMensual());
            boolean grande = plan.signum() != 0 && nz(e.getValorReal()).subtract(plan).abs().compareTo(plan.multiply(new BigDecimal("0.10"))) > 0;
            regla(grande && (e.getJustificacion() == null || e.getJustificacion().isBlank()), "B2");
        }
    }
    public void onProyeccionCaja(ProyeccionCaja e, boolean nuevo) {

    }
    public void onFlujoCaja(FlujoCaja e, boolean nuevo) {
        // B3: Ninguna filial puede proyectar caja por debajo de su mínimo sin que se genere alerta y una propuesta de préstamo entre filiales.
        {
            ProyeccionCaja p = e.getProyeccionCaja();
            BigDecimal[] s = proyectar(p, nuevo ? e : null);
            BigDecimal minimo = nz(p.getFilial().getCajaMinima());
            boolean bajo = false;
            for (int w = 1; w <= 13; w++) if (s[w].compareTo(minimo) < 0) bajo = true;
            if (bajo) p.setAlerta(true);
        }
    }
    public void onCuentaBancaria(CuentaBancaria e, boolean nuevo) {

    }
    public void onPrestamoIntercompania(PrestamoIntercompania e, boolean nuevo) {
        // B4: Un préstamo entre filiales requiere aprobación de la tesorería central.
        {
            regla(!"propuesto".equals(e.getEstado()) && !Boolean.TRUE.equals(e.getAprobadoTesoreria()), "B4");
        }
    }
    public void onProveedor(Proveedor e, boolean nuevo) {
        // B7: Antes de registrar o cambiar la cuenta de un proveedor se verifica su titularidad.
        {
            regla(!Boolean.TRUE.equals(ext.titularidad(e.getNit() + ":" + e.getCuentaBancaria()).get("titular")), "B7");
        }
    }
    public void onFacturaPorPagar(FacturaPorPagar e, boolean nuevo) {
        // B6: Una cuenta de proveedor modificada en los últimos cinco días no puede recibir pagos.
        {
            LocalDate cambio = e.getProveedor().getFechaCambioCuenta();
            regla("pagada".equals(e.getEstado()) && cambio != null && cambio.isAfter(LocalDate.now().minusDays(5)), "B6");
        }
    }
    public void onLotePago(LotePago e, boolean nuevo) {
        // B5: Un lote de más de 200 millones COP requiere dos aprobadores distintos.
        {
            if (!"borrador".equals(e.getEstado()) && nz(e.getValorTotal()).compareTo(new BigDecimal("200000000")) > 0) {
                long distintos = e.getId() == null ? 0 : aprobacionLoteRepo.findByLotePagoId(e.getId()).stream().filter(a -> "aprobado".equals(a.getDecision())).map(AprobacionLote::getAprobador).distinct().count();
                regla(distintos < 2, "B5");
            }
        }
    }
    public void onAprobacionLote(AprobacionLote e, boolean nuevo) {

    }
    public void onCreditoBancario(CreditoBancario e, boolean nuevo) {
        // B9: Una filial con un covenant incumplido no puede tomar deuda nueva.
        {
            if (nuevo) {
                boolean incumple = false;
                for (CreditoBancario cb : creditoBancarioRepo.findByFilialId(e.getFilial().getId()))
                    for (CovenantDeuda cov : covenantDeudaRepo.findByCreditoBancarioId(cb.getId()))
                        for (MedicionCovenantDeuda md : medicionCovenantDeudaRepo.findByCovenantDeudaId(cov.getId())) if (Boolean.FALSE.equals(md.getCumple())) incumple = true;
                regla(incumple, "B9");
            }
        }
    }
    public void onCuotaDeuda(CuotaDeuda e, boolean nuevo) {

    }
    public void onCovenantDeuda(CovenantDeuda e, boolean nuevo) {

    }
    public void onMedicionCovenantDeuda(MedicionCovenantDeuda e, boolean nuevo) {
        // B8: Un covenant a menos del 10 % de su límite genera alerta temprana.
        {
            CovenantDeuda c = e.getCovenantDeuda();
            BigDecimal lim = nz(c.getLimite());
            boolean maximo = "máximo".equals(c.getTipoLimite());
            e.setCumple(maximo ? nz(e.getValor()).compareTo(lim) <= 0 : nz(e.getValor()).compareTo(lim) >= 0);
            e.setAlertaTemprana(e.getCumple() && lim.signum() != 0 && nz(e.getValor()).subtract(lim).abs().compareTo(lim.multiply(new BigDecimal("0.10"))) < 0);
        }
    }
    public void onExposicion(Exposicion e, boolean nuevo) {

    }
    public void onForward(Forward e, boolean nuevo) {
        // B10: La razón de cobertura no puede superar el 100 % de la exposición (no se permite especular).
        {
            if ("activo".equals(e.getEstado())) {
                BigDecimal otros = forwardRepo.findByExposicionId(e.getExposicion().getId()).stream()
                    .filter(f -> !Objects.equals(f.getId(), e.getId()) && "activo".equals(f.getEstado())).map(f -> nz(f.getNominalUsd())).reduce(CERO, BigDecimal::add);
                regla(otros.add(nz(e.getNominalUsd())).compareTo(nz(e.getExposicion().getValorUsd())) > 0, "B10");
            }
        }
        // B11: Un forward no puede vencer después de su exposición asociada.
        {
            LocalDate pago = e.getExposicion().getFechaPago();
            regla(pago != null && e.getFechaVencimiento() != null && e.getFechaVencimiento().isAfter(pago), "B11");
        }
    }
    public void onValoracionForward(ValoracionForward e, boolean nuevo) {

    }

    public Map<String, Object> calcFilial(Filial e) {
        Map<String, Object> m = new LinkedHashMap<>();
        BigDecimal ebitda = CERO;
        for (Presupuesto p : presupuestoRepo.findByFilialId(e.getId())) {
            if (!"aprobado".equals(p.getEstado())) continue;
            for (LineaPresupuesto l : lineaPresupuestoRepo.findByPresupuestoId(p.getId()))
                for (EjecucionMensual x : ejecucionMensualRepo.findByLineaPresupuestoId(l.getId())) ebitda = "ingreso".equals(l.getTipo()) ? ebitda.add(nz(x.getValorReal())) : ebitda.subtract(nz(x.getValorReal()));
        }
        BigDecimal saldo = CERO;
        BigDecimal costo = CERO;
        for (CreditoBancario c : creditoBancarioRepo.findByFilialId(e.getId())) {
            BigDecimal s = cuotaDeudaRepo.findByCreditoBancarioId(c.getId()).stream().filter(q -> !"pagada".equals(q.getEstado())).map(q -> nz(q.getCapital())).reduce(CERO, BigDecimal::add);
            saldo = saldo.add(s);
            costo = costo.add(s.multiply(tasaVigente(c)));
        }
        double dpo = facturaPorPagarRepo.findAll().stream().filter(f -> Objects.equals(f.getFilial(), e.getNombre()) && f.getFecha() != null && f.getFechaPago() != null)
            .mapToLong(f -> ChronoUnit.DAYS.between(f.getFecha(), f.getFechaPago())).average().orElse(0);
        m.put("EBITDA real (presupuestos aprobados)", ebitda);
        m.put("Costo promedio ponderado de la deuda (%)", saldo.signum() == 0 ? CERO : costo.multiply(BigDecimal.valueOf(100)).divide(saldo, 2, RoundingMode.HALF_UP));
        m.put("Días promedio de pago (DPO)", BigDecimal.valueOf(dpo).setScale(1, RoundingMode.HALF_UP));
        return m;
    }
    public Map<String, Object> calcPresupuesto(Presupuesto e) {
        Map<String, Object> m = new LinkedHashMap<>();
        BigDecimal plan = CERO;
        BigDecimal real = CERO;
        for (LineaPresupuesto l : lineaPresupuestoRepo.findByPresupuestoId(e.getId())) {
            List<EjecucionMensual> ej = ejecucionMensualRepo.findByLineaPresupuestoId(l.getId());
            plan = plan.add(nz(l.getValorMensual()).multiply(BigDecimal.valueOf(ej.size())));
            for (EjecucionMensual x : ej) real = real.add(nz(x.getValorReal()));
        }
        m.put("Presupuestado (meses ejecutados)", plan);
        m.put("Real", real);
        m.put("Variación (%)", pct(real.subtract(plan), plan));
        return m;
    }
    public Map<String, Object> calcLineaPresupuesto(LineaPresupuesto e) {
        Map<String, Object> m = new LinkedHashMap<>();
        List<EjecucionMensual> ej = ejecucionMensualRepo.findByLineaPresupuestoId(e.getId());
        BigDecimal plan = nz(e.getValorMensual()).multiply(BigDecimal.valueOf(ej.size()));
        BigDecimal real = ej.stream().map(x -> nz(x.getValorReal())).reduce(CERO, BigDecimal::add);
        m.put("Variación presupuesto vs real (%)", pct(real.subtract(plan), plan));
        return m;
    }
    public Map<String, Object> calcEjecucionMensual(EjecucionMensual e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcProyeccionCaja(ProyeccionCaja e) {
        Map<String, Object> m = new LinkedHashMap<>();
        BigDecimal[] s = proyectar(e, null);
        int peor = 1;
        for (int w = 1; w <= 13; w++) if (s[w].compareTo(s[peor]) < 0) peor = w;
        BigDecimal minimo = nz(e.getFilial().getCajaMinima());
        m.put("Caja inicial", s[0]);
        m.put("Caja al final de la semana 13", s[13]);
        m.put("Semana de menor saldo", peor);
        m.put("Menor saldo proyectado", s[peor]);
        m.put("Propuesta de préstamo entre filiales", s[peor].compareTo(minimo) < 0 ? minimo.subtract(s[peor]) : CERO);
        return m;
    }
    public Map<String, Object> calcFlujoCaja(FlujoCaja e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcCuentaBancaria(CuentaBancaria e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcPrestamoIntercompania(PrestamoIntercompania e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcProveedor(Proveedor e) {
        Map<String, Object> m = new LinkedHashMap<>();
        double dpo = facturaPorPagarRepo.findByProveedorId(e.getId()).stream().filter(f -> f.getFecha() != null && f.getFechaPago() != null)
            .mapToLong(f -> ChronoUnit.DAYS.between(f.getFecha(), f.getFechaPago())).average().orElse(0);
        m.put("Días promedio de pago", BigDecimal.valueOf(dpo).setScale(1, RoundingMode.HALF_UP));
        m.put("Pendiente por pagar", facturaPorPagarRepo.findByProveedorId(e.getId()).stream().filter(f -> !"pagada".equals(f.getEstado())).map(f -> nz(f.getValor())).reduce(CERO, BigDecimal::add));
        return m;
    }
    public Map<String, Object> calcFacturaPorPagar(FacturaPorPagar e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcLotePago(LotePago e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Aprobadores distintos", aprobacionLoteRepo.findByLotePagoId(e.getId()).stream().filter(a -> "aprobado".equals(a.getDecision())).map(AprobacionLote::getAprobador).distinct().count());
        m.put("Requiere doble firma", nz(e.getValorTotal()).compareTo(new BigDecimal("200000000")) > 0 ? "sí" : "no");
        return m;
    }
    public Map<String, Object> calcAprobacionLote(AprobacionLote e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcCreditoBancario(CreditoBancario e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Tasa vigente (%)", tasaVigente(e).multiply(BigDecimal.valueOf(100)).setScale(2, RoundingMode.HALF_UP));
        m.put("Saldo de capital", cuotaDeudaRepo.findByCreditoBancarioId(e.getId()).stream().filter(q -> !"pagada".equals(q.getEstado())).map(q -> nz(q.getCapital())).reduce(CERO, BigDecimal::add));
        return m;
    }
    public Map<String, Object> calcCuotaDeuda(CuotaDeuda e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcCovenantDeuda(CovenantDeuda e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcMedicionCovenantDeuda(MedicionCovenantDeuda e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcExposicion(Exposicion e) {
        Map<String, Object> m = new LinkedHashMap<>();
        BigDecimal cubierto = forwardRepo.findByExposicionId(e.getId()).stream().filter(f -> "activo".equals(f.getEstado())).map(f -> nz(f.getNominalUsd())).reduce(CERO, BigDecimal::add);
        m.put("Cubierto (USD)", cubierto);
        m.put("Razón de cobertura (%)", pct(cubierto, e.getValorUsd()));
        return m;
    }
    public Map<String, Object> calcForward(Forward e) {
        Map<String, Object> m = new LinkedHashMap<>();
        BigDecimal trm = new BigDecimal(ext.tasasDia(LocalDate.now().toString()).get("trm").toString());
        BigDecimal pyg = trm.subtract(nz(e.getTasaPactada())).multiply(nz(e.getNominalUsd())).setScale(0, RoundingMode.HALF_UP);
        m.put("TRM de hoy", trm);
        m.put("Utilidad o pérdida del forward (COP)", pyg);
        m.put("Ahorro frente a no haber cubierto (COP)", pyg.max(CERO));
        return m;
    }
    public Map<String, Object> calcValoracionForward(ValoracionForward e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
}
