package co.grupoandino.tesoreria.controller;

import co.grupoandino.tesoreria.dto.LotePagoDTO;
import co.grupoandino.tesoreria.service.LotePagoService;
import co.grupoandino.tesoreria.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/lotes-pago")
public class LotePagoController {
    private final LotePagoService service;
    private final PdfService pdf;

    public LotePagoController(LotePagoService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<LotePagoDTO> list(@RequestParam(required = false) Long parentId) {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public LotePagoDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Lote de pago", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LotePagoDTO create(@RequestBody LotePagoDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public LotePagoDTO update(@PathVariable Long id, @RequestBody LotePagoDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
