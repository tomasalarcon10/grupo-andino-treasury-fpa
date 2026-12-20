package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.MedicionCovenantDeudaDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.MedicionCovenantDeuda;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class MedicionCovenantDeudaService {
    private final MedicionCovenantDeudaRepository repo;
    private final CovenantDeudaRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public MedicionCovenantDeudaService(MedicionCovenantDeudaRepository repo, CovenantDeudaRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<MedicionCovenantDeudaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<MedicionCovenantDeudaDTO> findByParent(Long parentId) {
        return repo.findByCovenantDeudaId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public MedicionCovenantDeudaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcMedicionCovenantDeuda(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        MedicionCovenantDeuda e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Trimestre", e.getTrimestre());
        m.put("Valor", e.getValor());
        m.put("Cumple", e.getCumple());
        m.put("Alerta temprana", e.getAlertaTemprana());
        m.putAll(rules.calcMedicionCovenantDeuda(e));
        return m;
    }

    @Transactional
    public MedicionCovenantDeudaDTO create(MedicionCovenantDeudaDTO dto) {
        MedicionCovenantDeuda e = new MedicionCovenantDeuda();
        apply(dto, e);
        rules.onMedicionCovenantDeuda(e, true);
        e = repo.save(e);
        audit.log("CREAR", "MedicionCovenantDeuda", e.getId());
        return toDto(e);
    }

    @Transactional
    public MedicionCovenantDeudaDTO update(Long id, MedicionCovenantDeudaDTO dto) {
        MedicionCovenantDeuda e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onMedicionCovenantDeuda(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "MedicionCovenantDeuda", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "MedicionCovenantDeuda", id);
    }

    private MedicionCovenantDeuda get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("MedicionCovenantDeuda", id));
    }

    private void apply(MedicionCovenantDeudaDTO dto, MedicionCovenantDeuda e) {
        e.setTrimestre(dto.getTrimestre());
        e.setValor(dto.getValor());
        e.setCumple(dto.getCumple());
        e.setAlertaTemprana(dto.getAlertaTemprana());
        if (dto.getCovenantDeudaId() == null) throw new BusinessException("REQ", "CovenantDeuda");
        e.setCovenantDeuda(parentRepo.findById(dto.getCovenantDeudaId()).orElseThrow(() -> new NotFoundException("CovenantDeuda", dto.getCovenantDeudaId())));
    }

    private MedicionCovenantDeudaDTO toDto(MedicionCovenantDeuda e) {
        MedicionCovenantDeudaDTO d = mapper.map(e, MedicionCovenantDeudaDTO.class);
        if (e.getCovenantDeuda() != null) d.setCovenantDeudaId(e.getCovenantDeuda().getId());
        return d;
    }
}
