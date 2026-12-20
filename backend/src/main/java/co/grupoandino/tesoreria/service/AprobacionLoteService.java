package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.AprobacionLoteDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.AprobacionLote;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AprobacionLoteService {
    private final AprobacionLoteRepository repo;
    private final LotePagoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public AprobacionLoteService(AprobacionLoteRepository repo, LotePagoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<AprobacionLoteDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<AprobacionLoteDTO> findByParent(Long parentId) {
        return repo.findByLotePagoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public AprobacionLoteDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcAprobacionLote(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        AprobacionLote e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Aprobador", e.getAprobador());
        m.put("Fecha", e.getFecha());
        m.put("Decisión", e.getDecision());
        m.putAll(rules.calcAprobacionLote(e));
        return m;
    }

    @Transactional
    public AprobacionLoteDTO create(AprobacionLoteDTO dto) {
        AprobacionLote e = new AprobacionLote();
        apply(dto, e);
        rules.onAprobacionLote(e, true);
        e = repo.save(e);
        audit.log("CREAR", "AprobacionLote", e.getId());
        return toDto(e);
    }

    @Transactional
    public AprobacionLoteDTO update(Long id, AprobacionLoteDTO dto) {
        AprobacionLote e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onAprobacionLote(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "AprobacionLote", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "AprobacionLote", id);
    }

    private AprobacionLote get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("AprobacionLote", id));
    }

    private void apply(AprobacionLoteDTO dto, AprobacionLote e) {
        e.setAprobador(dto.getAprobador());
        e.setFecha(dto.getFecha());
        Opciones.validar("Decisión", dto.getDecision(), "aprobado", "rechazado");
        e.setDecision(dto.getDecision());
        if (dto.getLotePagoId() == null) throw new BusinessException("REQ", "LotePago");
        e.setLotePago(parentRepo.findById(dto.getLotePagoId()).orElseThrow(() -> new NotFoundException("LotePago", dto.getLotePagoId())));
    }

    private AprobacionLoteDTO toDto(AprobacionLote e) {
        AprobacionLoteDTO d = mapper.map(e, AprobacionLoteDTO.class);
        if (e.getLotePago() != null) d.setLotePagoId(e.getLotePago().getId());
        return d;
    }
}
