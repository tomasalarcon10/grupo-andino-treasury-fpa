package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.FlujoCajaDTO;
import co.grupoandino.tesoreria.service.FlujoCajaService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/flujos-caja")
public class FlujoCajaController {
    private final FlujoCajaService service;
    private final PdfService pdf;

    public FlujoCajaController(FlujoCajaService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<FlujoCajaDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public FlujoCajaDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Flujo de caja", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FlujoCajaDTO create(@RequestBody FlujoCajaDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public FlujoCajaDTO update(@PathVariable Long id, @RequestBody FlujoCajaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
