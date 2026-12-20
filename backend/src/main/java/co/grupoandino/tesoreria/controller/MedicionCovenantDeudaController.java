package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.MedicionCovenantDeudaDTO;
import co.grupoandino.tesoreria.service.MedicionCovenantDeudaService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mediciones")
public class MedicionCovenantDeudaController {
    private final MedicionCovenantDeudaService service;
    private final PdfService pdf;

    public MedicionCovenantDeudaController(MedicionCovenantDeudaService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<MedicionCovenantDeudaDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public MedicionCovenantDeudaDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Medición trimestral", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MedicionCovenantDeudaDTO create(@RequestBody MedicionCovenantDeudaDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public MedicionCovenantDeudaDTO update(@PathVariable Long id, @RequestBody MedicionCovenantDeudaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
