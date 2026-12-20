package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.CuentaBancariaDTO;
import co.grupoandino.tesoreria.service.CuentaBancariaService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cuentas-bancarias")
public class CuentaBancariaController {
    private final CuentaBancariaService service;
    private final PdfService pdf;

    public CuentaBancariaController(CuentaBancariaService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<CuentaBancariaDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public CuentaBancariaDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Cuenta bancaria", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CuentaBancariaDTO create(@RequestBody CuentaBancariaDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public CuentaBancariaDTO update(@PathVariable Long id, @RequestBody CuentaBancariaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
