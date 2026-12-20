package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.PresupuestoDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.Presupuesto;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class PresupuestoService {
    private final PresupuestoRepository repo;
    private final FilialRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public PresupuestoService(PresupuestoRepository repo, FilialRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PresupuestoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<PresupuestoDTO> findByParent(Long parentId) {
        return repo.findByFilialId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PresupuestoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcPresupuesto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Presupuesto e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Año", e.getAnio());
        m.put("Versión", e.getNumeroVersion());
        m.put("Estado", e.getEstado());
        m.put("Notas", e.getNotas());
        m.putAll(rules.calcPresupuesto(e));
        return m;
    }

    @Transactional
    public PresupuestoDTO create(PresupuestoDTO dto) {
        Presupuesto e = new Presupuesto();
        apply(dto, e);
        rules.onPresupuesto(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Presupuesto", e.getId());
        return toDto(e);
    }

    @Transactional
    public PresupuestoDTO update(Long id, PresupuestoDTO dto) {
        Presupuesto e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onPresupuesto(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Presupuesto", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Presupuesto", id);
    }

    private Presupuesto get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Presupuesto", id));
    }

    private void apply(PresupuestoDTO dto, Presupuesto e) {
        e.setAnio(dto.getAnio());
        e.setNumeroVersion(dto.getNumeroVersion());
        Opciones.validar("Estado", dto.getEstado(), "aprobado", "borrador", "en revisi\u00f3n");
        e.setEstado(dto.getEstado());
        e.setNotas(dto.getNotas());
        if (dto.getFilialId() == null) throw new BusinessException("REQ", "Filial");
        e.setFilial(parentRepo.findById(dto.getFilialId()).orElseThrow(() -> new NotFoundException("Filial", dto.getFilialId())));
    }

    private PresupuestoDTO toDto(Presupuesto e) {
        PresupuestoDTO d = mapper.map(e, PresupuestoDTO.class);
        if (e.getFilial() != null) d.setFilialId(e.getFilial().getId());
        return d;
    }
}
