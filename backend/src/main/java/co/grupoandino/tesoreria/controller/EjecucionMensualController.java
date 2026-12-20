package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.EjecucionMensualDTO;
import co.grupoandino.tesoreria.service.EjecucionMensualService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ejecuciones")
public class EjecucionMensualController {
    private final EjecucionMensualService service;
    private final PdfService pdf;

    public EjecucionMensualController(EjecucionMensualService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<EjecucionMensualDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public EjecucionMensualDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Ejecución mensual", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EjecucionMensualDTO create(@RequestBody EjecucionMensualDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public EjecucionMensualDTO update(@PathVariable Long id, @RequestBody EjecucionMensualDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
