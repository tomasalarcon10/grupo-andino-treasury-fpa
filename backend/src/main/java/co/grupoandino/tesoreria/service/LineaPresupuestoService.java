package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.LineaPresupuestoDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.LineaPresupuesto;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class LineaPresupuestoService {
    private final LineaPresupuestoRepository repo;
    private final PresupuestoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public LineaPresupuestoService(LineaPresupuestoRepository repo, PresupuestoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<LineaPresupuestoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<LineaPresupuestoDTO> findByParent(Long parentId) {
        return repo.findByPresupuestoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public LineaPresupuestoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcLineaPresupuesto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        LineaPresupuesto e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Cuenta", e.getCuenta());
        m.put("Tipo", e.getTipo());
        m.put("Centro de costo", e.getCentroCosto());
        m.put("Valor por mes", e.getValorMensual());
        m.putAll(rules.calcLineaPresupuesto(e));
        return m;
    }

    @Transactional
    public LineaPresupuestoDTO create(LineaPresupuestoDTO dto) {
        LineaPresupuesto e = new LineaPresupuesto();
        apply(dto, e);
        rules.onLineaPresupuesto(e, true);
        e = repo.save(e);
        audit.log("CREAR", "LineaPresupuesto", e.getId());
        return toDto(e);
    }

    @Transactional
    public LineaPresupuestoDTO update(Long id, LineaPresupuestoDTO dto) {
        LineaPresupuesto e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onLineaPresupuesto(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "LineaPresupuesto", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "LineaPresupuesto", id);
    }

    private LineaPresupuesto get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("LineaPresupuesto", id));
    }

    private void apply(LineaPresupuestoDTO dto, LineaPresupuesto e) {
        e.setCuenta(dto.getCuenta());
        Opciones.validar("Tipo", dto.getTipo(), "ingreso", "costo", "gasto");
        e.setTipo(dto.getTipo());
        e.setCentroCosto(dto.getCentroCosto());
        e.setValorMensual(dto.getValorMensual());
        if (dto.getPresupuestoId() == null) throw new BusinessException("REQ", "Presupuesto");
        e.setPresupuesto(parentRepo.findById(dto.getPresupuestoId()).orElseThrow(() -> new NotFoundException("Presupuesto", dto.getPresupuestoId())));
    }

    private LineaPresupuestoDTO toDto(LineaPresupuesto e) {
        LineaPresupuestoDTO d = mapper.map(e, LineaPresupuestoDTO.class);
        if (e.getPresupuesto() != null) d.setPresupuestoId(e.getPresupuesto().getId());
        return d;
    }
}
