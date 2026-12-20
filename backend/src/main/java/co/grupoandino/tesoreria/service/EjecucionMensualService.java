package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.EjecucionMensualDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.EjecucionMensual;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class EjecucionMensualService {
    private final EjecucionMensualRepository repo;
    private final LineaPresupuestoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public EjecucionMensualService(EjecucionMensualRepository repo, LineaPresupuestoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<EjecucionMensualDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<EjecucionMensualDTO> findByParent(Long parentId) {
        return repo.findByLineaPresupuestoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public EjecucionMensualDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcEjecucionMensual(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        EjecucionMensual e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Mes", e.getMes());
        m.put("Valor real", e.getValorReal());
        m.put("Justificación del gerente", e.getJustificacion());
        m.putAll(rules.calcEjecucionMensual(e));
        return m;
    }

    @Transactional
    public EjecucionMensualDTO create(EjecucionMensualDTO dto) {
        EjecucionMensual e = new EjecucionMensual();
        apply(dto, e);
        rules.onEjecucionMensual(e, true);
        e = repo.save(e);
        audit.log("CREAR", "EjecucionMensual", e.getId());
        return toDto(e);
    }

    @Transactional
    public EjecucionMensualDTO update(Long id, EjecucionMensualDTO dto) {
        EjecucionMensual e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onEjecucionMensual(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "EjecucionMensual", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "EjecucionMensual", id);
    }

    private EjecucionMensual get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("EjecucionMensual", id));
    }

    private void apply(EjecucionMensualDTO dto, EjecucionMensual e) {
        e.setMes(dto.getMes());
        e.setValorReal(dto.getValorReal());
        e.setJustificacion(dto.getJustificacion());
        if (dto.getLineaPresupuestoId() == null) throw new BusinessException("REQ", "LineaPresupuesto");
        e.setLineaPresupuesto(parentRepo.findById(dto.getLineaPresupuestoId()).orElseThrow(() -> new NotFoundException("LineaPresupuesto", dto.getLineaPresupuestoId())));
    }

    private EjecucionMensualDTO toDto(EjecucionMensual e) {
        EjecucionMensualDTO d = mapper.map(e, EjecucionMensualDTO.class);
        if (e.getLineaPresupuesto() != null) d.setLineaPresupuestoId(e.getLineaPresupuesto().getId());
        return d;
    }
}
