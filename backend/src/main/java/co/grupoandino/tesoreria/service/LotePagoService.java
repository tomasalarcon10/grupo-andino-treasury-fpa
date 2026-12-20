package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.LotePagoDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.LotePago;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class LotePagoService {
    private final LotePagoRepository repo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public LotePagoService(LotePagoRepository repo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<LotePagoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public LotePagoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcLotePago(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        LotePago e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Código", e.getCodigo());
        m.put("Fecha", e.getFecha());
        m.put("Valor total", e.getValorTotal());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcLotePago(e));
        return m;
    }

    @Transactional
    public LotePagoDTO create(LotePagoDTO dto) {
        LotePago e = new LotePago();
        apply(dto, e);
        rules.onLotePago(e, true);
        e = repo.save(e);
        audit.log("CREAR", "LotePago", e.getId());
        return toDto(e);
    }

    @Transactional
    public LotePagoDTO update(Long id, LotePagoDTO dto) {
        LotePago e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onLotePago(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "LotePago", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "LotePago", id);
    }

    private LotePago get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("LotePago", id));
    }

    private void apply(LotePagoDTO dto, LotePago e) {
        e.setCodigo(dto.getCodigo());
        e.setFecha(dto.getFecha());
        e.setValorTotal(dto.getValorTotal());
        Opciones.validar("Estado", dto.getEstado(), "pagado", "aprobado", "borrador");
        e.setEstado(dto.getEstado());
        e.setSoporte(dto.getSoporte());
    }

    private LotePagoDTO toDto(LotePago e) {
        LotePagoDTO d = mapper.map(e, LotePagoDTO.class);
        return d;
    }
}
