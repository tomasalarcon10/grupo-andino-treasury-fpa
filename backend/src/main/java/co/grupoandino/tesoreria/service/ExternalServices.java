package co.grupoandino.tesoreria.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** Simulated external services (deterministic, no network) so the project runs anywhere. */
@Service
public class ExternalServices {
    static int h(String s) { return Math.abs(s == null ? 0 : s.hashCode()); }

    /** Simulated: official TRM and IBR of the day */
    public Map<String, Object> tasasDia(String fecha) {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("fecha", fecha);
        r.put("trm", BigDecimal.valueOf(395000 + h(fecha) % 40000, 2));
        r.put("ibr", BigDecimal.valueOf(850 + h(fecha) % 40, 4));
        return r;
    }
    /** Simulated: bank-account ownership check (NIT:account) */
    public Map<String, Object> titularidad(String nitCuenta) {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("consulta", nitCuenta);
        r.put("titular", nitCuenta != null && nitCuenta.contains(":") && !nitCuenta.endsWith(":") && h(nitCuenta) % 11 != 0);
        return r;
    }
}
