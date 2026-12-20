package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.PrestamoIntercompaniaDTO;
import co.grupoandino.tesoreria.service.PrestamoIntercompaniaService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prestamos-intercompania")
public class PrestamoIntercompaniaController {
    private final PrestamoIntercompaniaService service;
    private final PdfService pdf;

    public PrestamoIntercompaniaController(PrestamoIntercompaniaService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<PrestamoIntercompaniaDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public PrestamoIntercompaniaDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Préstamo entre filiales", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrestamoIntercompaniaDTO create(@RequestBody PrestamoIntercompaniaDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public PrestamoIntercompaniaDTO update(@PathVariable Long id, @RequestBody PrestamoIntercompaniaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
