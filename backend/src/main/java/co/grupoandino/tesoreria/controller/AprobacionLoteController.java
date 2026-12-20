package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.AprobacionLoteDTO;
import co.grupoandino.tesoreria.service.AprobacionLoteService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/aprobaciones")
public class AprobacionLoteController {
    private final AprobacionLoteService service;
    private final PdfService pdf;

    public AprobacionLoteController(AprobacionLoteService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<AprobacionLoteDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public AprobacionLoteDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Aprobación", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AprobacionLoteDTO create(@RequestBody AprobacionLoteDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public AprobacionLoteDTO update(@PathVariable Long id, @RequestBody AprobacionLoteDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
