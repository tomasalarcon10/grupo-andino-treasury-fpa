package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.CreditoBancarioDTO;
import co.grupoandino.tesoreria.service.CreditoBancarioService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/creditos-bancarios")
public class CreditoBancarioController {
    private final CreditoBancarioService service;
    private final PdfService pdf;

    public CreditoBancarioController(CreditoBancarioService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<CreditoBancarioDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public CreditoBancarioDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Crédito bancario", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreditoBancarioDTO create(@RequestBody CreditoBancarioDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public CreditoBancarioDTO update(@PathVariable Long id, @RequestBody CreditoBancarioDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
