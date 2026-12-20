package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.PrestamoIntercompaniaDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.PrestamoIntercompania;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class PrestamoIntercompaniaService {
    private final PrestamoIntercompaniaRepository repo;
    private final FilialRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public PrestamoIntercompaniaService(PrestamoIntercompaniaRepository repo, FilialRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PrestamoIntercompaniaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<PrestamoIntercompaniaDTO> findByParent(Long parentId) {
        return repo.findByFilialId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PrestamoIntercompaniaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcPrestamoIntercompania(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        PrestamoIntercompania e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Filial que presta", e.getFilialOtorgante());
        m.put("Monto", e.getMonto());
        m.put("Fecha", e.getFecha());
        m.put("Tasa", e.getTasa());
        m.put("Aprobado por la tesorería central", e.getAprobadoTesoreria());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcPrestamoIntercompania(e));
        return m;
    }

    @Transactional
    public PrestamoIntercompaniaDTO create(PrestamoIntercompaniaDTO dto) {
        PrestamoIntercompania e = new PrestamoIntercompania();
        apply(dto, e);
        rules.onPrestamoIntercompania(e, true);
        e = repo.save(e);
        audit.log("CREAR", "PrestamoIntercompania", e.getId());
        return toDto(e);
    }

    @Transactional
    public PrestamoIntercompaniaDTO update(Long id, PrestamoIntercompaniaDTO dto) {
        PrestamoIntercompania e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onPrestamoIntercompania(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "PrestamoIntercompania", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "PrestamoIntercompania", id);
    }

    private PrestamoIntercompania get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("PrestamoIntercompania", id));
    }

    private void apply(PrestamoIntercompaniaDTO dto, PrestamoIntercompania e) {
        e.setFilialOtorgante(dto.getFilialOtorgante());
        e.setMonto(dto.getMonto());
        e.setFecha(dto.getFecha());
        e.setTasa(dto.getTasa());
        e.setAprobadoTesoreria(dto.getAprobadoTesoreria());
        Opciones.validar("Estado", dto.getEstado(), "propuesto", "aprobado", "desembolsado", "pagado");
        e.setEstado(dto.getEstado());
        if (dto.getFilialId() == null) throw new BusinessException("REQ", "Filial");
        e.setFilial(parentRepo.findById(dto.getFilialId()).orElseThrow(() -> new NotFoundException("Filial", dto.getFilialId())));
    }

    private PrestamoIntercompaniaDTO toDto(PrestamoIntercompania e) {
        PrestamoIntercompaniaDTO d = mapper.map(e, PrestamoIntercompaniaDTO.class);
        if (e.getFilial() != null) d.setFilialId(e.getFilial().getId());
        return d;
    }
}
