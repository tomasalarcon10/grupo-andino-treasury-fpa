package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.CovenantDeudaDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.CovenantDeuda;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CovenantDeudaService {
    private final CovenantDeudaRepository repo;
    private final CreditoBancarioRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CovenantDeudaService(CovenantDeudaRepository repo, CreditoBancarioRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CovenantDeudaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CovenantDeudaDTO> findByParent(Long parentId) {
        return repo.findByCreditoBancarioId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CovenantDeudaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCovenantDeuda(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        CovenantDeuda e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Indicador", e.getIndicador());
        m.put("Límite", e.getLimite());
        m.put("Tipo de límite", e.getTipoLimite());
        m.putAll(rules.calcCovenantDeuda(e));
        return m;
    }

    @Transactional
    public CovenantDeudaDTO create(CovenantDeudaDTO dto) {
        CovenantDeuda e = new CovenantDeuda();
        apply(dto, e);
        rules.onCovenantDeuda(e, true);
        e = repo.save(e);
        audit.log("CREAR", "CovenantDeuda", e.getId());
        return toDto(e);
    }

    @Transactional
    public CovenantDeudaDTO update(Long id, CovenantDeudaDTO dto) {
        CovenantDeuda e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCovenantDeuda(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "CovenantDeuda", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "CovenantDeuda", id);
    }

    private CovenantDeuda get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("CovenantDeuda", id));
    }

    private void apply(CovenantDeudaDTO dto, CovenantDeuda e) {
        Opciones.validar("Indicador", dto.getIndicador(), "deuda neta / EBITDA", "cobertura de intereses");
        e.setIndicador(dto.getIndicador());
        e.setLimite(dto.getLimite());
        Opciones.validar("Tipo de límite", dto.getTipoLimite(), "m\u00e1ximo", "m\u00ednimo");
        e.setTipoLimite(dto.getTipoLimite());
        if (dto.getCreditoBancarioId() == null) throw new BusinessException("REQ", "CreditoBancario");
        e.setCreditoBancario(parentRepo.findById(dto.getCreditoBancarioId()).orElseThrow(() -> new NotFoundException("CreditoBancario", dto.getCreditoBancarioId())));
    }

    private CovenantDeudaDTO toDto(CovenantDeuda e) {
        CovenantDeudaDTO d = mapper.map(e, CovenantDeudaDTO.class);
        if (e.getCreditoBancario() != null) d.setCreditoBancarioId(e.getCreditoBancario().getId());
        return d;
    }
}
