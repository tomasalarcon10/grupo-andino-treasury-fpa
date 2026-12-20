package co.grupoandino.tesoreria;

import co.grupoandino.tesoreria.dto.*;
import co.grupoandino.tesoreria.exception.BusinessException;
import co.grupoandino.tesoreria.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ApplicationTests {
    @Autowired MockMvc mvc;
    @Autowired FilialService filialService;
    @Autowired PresupuestoService presupuestoService;
    @Autowired LineaPresupuestoService lineaPresupuestoService;
    @Autowired EjecucionMensualService ejecucionMensualService;
    @Autowired ProyeccionCajaService proyeccionCajaService;
    @Autowired FlujoCajaService flujoCajaService;
    @Autowired CuentaBancariaService cuentaBancariaService;
    @Autowired PrestamoIntercompaniaService prestamoIntercompaniaService;
    @Autowired ProveedorService proveedorService;
    @Autowired FacturaPorPagarService facturaPorPagarService;
    @Autowired LotePagoService lotePagoService;
    @Autowired AprobacionLoteService aprobacionLoteService;
    @Autowired CreditoBancarioService creditoBancarioService;
    @Autowired CuotaDeudaService cuotaDeudaService;
    @Autowired CovenantDeudaService covenantDeudaService;
    @Autowired MedicionCovenantDeudaService medicionCovenantDeudaService;
    @Autowired ExposicionService exposicionService;
    @Autowired ForwardService forwardService;
    @Autowired ValoracionForwardService valoracionForwardService;

    @Test
    void everyResourceListsReportsAndCalculates() throws Exception {
        mvc.perform(get("/api/filiales")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/filiales/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/filiales/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/presupuestos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/presupuestos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/presupuestos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/lineas-presupuesto")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/lineas-presupuesto/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/lineas-presupuesto/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/ejecuciones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/ejecuciones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/ejecuciones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/proyecciones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/proyecciones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/proyecciones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/flujos-caja")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/flujos-caja/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/flujos-caja/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/cuentas-bancarias")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/cuentas-bancarias/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/cuentas-bancarias/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/prestamos-intercompania")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/prestamos-intercompania/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/prestamos-intercompania/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/proveedores")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/proveedores/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/proveedores/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/facturas-por-pagar")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/facturas-por-pagar/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/facturas-por-pagar/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/lotes-pago")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/lotes-pago/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/lotes-pago/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/aprobaciones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/aprobaciones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/aprobaciones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/creditos-bancarios")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/creditos-bancarios/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/creditos-bancarios/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/cuotas-deuda")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/cuotas-deuda/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/cuotas-deuda/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/covenants")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/covenants/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/covenants/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/mediciones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/mediciones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/mediciones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/exposiciones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/exposiciones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/exposiciones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/forwards")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/forwards/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/forwards/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/valoraciones-forward")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/valoraciones-forward/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/valoraciones-forward/1/calc")).andExpect(status().isOk());
    }

    @Test
    void enumeratedValuesAreValidated() {
        assertThrows(BusinessException.class, () -> {
            FilialDTO d = filialService.findById(1L);
            d.setSector("valor-invalido");
            filialService.update(1L, d);
        });
    }

    @Test
    void staleVersionIsRejected() {
        FilialDTO d = filialService.findById(1L);
        d.setVersion(99L);
        assertThrows(RuntimeException.class, () -> filialService.update(1L, d));
    }

    @Test
    void b1ApprovedBudgetIsLocked() {
        LineaPresupuestoDTO l = new LineaPresupuestoDTO();
        l.setPresupuestoId(1L);
        l.setCuenta("Nueva cuenta");
        l.setTipo("gasto");
        l.setCentroCosto("Administración");
        l.setValorMensual(new BigDecimal("1000000"));
        assertEquals("B1", assertThrows(BusinessException.class, () -> lineaPresupuestoService.create(l)).getCodigo());
    }

    @Test
    void b2LargeVarianceNeedsJustification() {
        EjecucionMensualDTO x = new EjecucionMensualDTO();
        x.setLineaPresupuestoId(1L);
        x.setMes(12);
        x.setValorReal(new BigDecimal("6000000000"));
        assertEquals("B2", assertThrows(BusinessException.class, () -> ejecucionMensualService.create(x)).getCodigo());
        x.setJustificacion("Venta extraordinaria de fin de año");
        assertNotNull(ejecucionMensualService.create(x).getId());
    }

    @Test
    void b5LargeBatchNeedsTwoApprovers() {
        LotePagoDTO lote = new LotePagoDTO();
        lote.setCodigo("LOT-TEST");
        lote.setFecha(LocalDate.now());
        lote.setValorTotal(new BigDecimal("300000000"));
        lote.setEstado("aprobado");
        assertEquals("B5", assertThrows(BusinessException.class, () -> lotePagoService.create(lote)).getCodigo());
    }

    @Test
    void b10HedgeCannotExceedExposure() {
        ForwardDTO f = new ForwardDTO();
        f.setExposicionId(1L);
        f.setBanco("Bancolombia");
        f.setNominalUsd(new BigDecimal("500000"));
        f.setTasaPactada(new BigDecimal("4100"));
        f.setFechaVencimiento(LocalDate.of(2027, 3, 1));
        f.setEstado("activo");
        assertEquals("B10", assertThrows(BusinessException.class, () -> forwardService.create(f)).getCodigo());
    }

    @Test
    void b11ForwardCannotOutliveExposure() {
        ForwardDTO f = new ForwardDTO();
        f.setExposicionId(1L);
        f.setBanco("Bancolombia");
        f.setNominalUsd(new BigDecimal("1000"));
        f.setTasaPactada(new BigDecimal("4100"));
        f.setFechaVencimiento(LocalDate.of(2027, 12, 31));
        f.setEstado("activo");
        assertEquals("B11", assertThrows(BusinessException.class, () -> forwardService.create(f)).getCodigo());
    }
}
