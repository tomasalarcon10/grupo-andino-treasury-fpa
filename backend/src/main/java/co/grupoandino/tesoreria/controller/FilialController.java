package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.FilialDTO;
import co.grupoandino.tesoreria.service.FilialService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/filiales")
public class FilialController {
    private final FilialService service;
    private final PdfService pdf;

    public FilialController(FilialService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<FilialDTO> list(@RequestParam(required = false) Long parentId) {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public FilialDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Filial", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FilialDTO create(@RequestBody FilialDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public FilialDTO update(@PathVariable Long id, @RequestBody FilialDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
