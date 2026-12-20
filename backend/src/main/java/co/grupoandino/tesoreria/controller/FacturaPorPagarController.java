package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.FacturaPorPagarDTO;
import co.grupoandino.tesoreria.service.FacturaPorPagarService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/facturas-por-pagar")
public class FacturaPorPagarController {
    private final FacturaPorPagarService service;
    private final PdfService pdf;

    public FacturaPorPagarController(FacturaPorPagarService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<FacturaPorPagarDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public FacturaPorPagarDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Factura por pagar", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FacturaPorPagarDTO create(@RequestBody FacturaPorPagarDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public FacturaPorPagarDTO update(@PathVariable Long id, @RequestBody FacturaPorPagarDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
