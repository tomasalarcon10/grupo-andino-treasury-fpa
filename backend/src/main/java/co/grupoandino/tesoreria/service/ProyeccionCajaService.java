package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.ProyeccionCajaDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.ProyeccionCaja;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProyeccionCajaService {
    private final ProyeccionCajaRepository repo;
    private final FilialRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ProyeccionCajaService(ProyeccionCajaRepository repo, FilialRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ProyeccionCajaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ProyeccionCajaDTO> findByParent(Long parentId) {
        return repo.findByFilialId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ProyeccionCajaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcProyeccionCaja(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        ProyeccionCaja e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Semana de inicio", e.getSemanaInicio());
        m.put("Alerta de caja mínima", e.getAlerta());
        m.put("Observación", e.getObservacion());
        m.putAll(rules.calcProyeccionCaja(e));
        return m;
    }

    @Transactional
    public ProyeccionCajaDTO create(ProyeccionCajaDTO dto) {
        ProyeccionCaja e = new ProyeccionCaja();
        apply(dto, e);
        rules.onProyeccionCaja(e, true);
        e = repo.save(e);
        audit.log("CREAR", "ProyeccionCaja", e.getId());
        return toDto(e);
    }

    @Transactional
    public ProyeccionCajaDTO update(Long id, ProyeccionCajaDTO dto) {
        ProyeccionCaja e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onProyeccionCaja(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "ProyeccionCaja", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "ProyeccionCaja", id);
    }

    private ProyeccionCaja get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("ProyeccionCaja", id));
    }

    private void apply(ProyeccionCajaDTO dto, ProyeccionCaja e) {
        e.setSemanaInicio(dto.getSemanaInicio());
        e.setAlerta(dto.getAlerta());
        e.setObservacion(dto.getObservacion());
        if (dto.getFilialId() == null) throw new BusinessException("REQ", "Filial");
        e.setFilial(parentRepo.findById(dto.getFilialId()).orElseThrow(() -> new NotFoundException("Filial", dto.getFilialId())));
    }

    private ProyeccionCajaDTO toDto(ProyeccionCaja e) {
        ProyeccionCajaDTO d = mapper.map(e, ProyeccionCajaDTO.class);
        if (e.getFilial() != null) d.setFilialId(e.getFilial().getId());
        return d;
    }
}
