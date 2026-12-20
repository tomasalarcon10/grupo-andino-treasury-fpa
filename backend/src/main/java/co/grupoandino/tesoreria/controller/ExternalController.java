package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.service.ExternalServices;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/externo")
public class ExternalController {
    private final ExternalServices ext;

    public ExternalController(ExternalServices ext) {
        this.ext = ext;
    }

    @GetMapping("/tasas/{fecha}")
    public Map<String, Object> tasasDia(@PathVariable String fecha) {
        return ext.tasasDia(fecha);
    }
    @GetMapping("/titularidad/{nitCuenta}")
    public Map<String, Object> titularidad(@PathVariable String nitCuenta) {
        return ext.titularidad(nitCuenta);
    }
}
