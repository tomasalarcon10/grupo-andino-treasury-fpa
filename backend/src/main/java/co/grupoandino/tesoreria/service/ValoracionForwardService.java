package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.ValoracionForwardDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.ValoracionForward;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ValoracionForwardService {
    private final ValoracionForwardRepository repo;
    private final ForwardRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ValoracionForwardService(ValoracionForwardRepository repo, ForwardRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ValoracionForwardDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ValoracionForwardDTO> findByParent(Long parentId) {
        return repo.findByForwardId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ValoracionForwardDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcValoracionForward(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        ValoracionForward e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Fecha", e.getFecha());
        m.put("TRM", e.getTrm());
        m.put("Valor a mercado (COP)", e.getValorMercado());
        m.putAll(rules.calcValoracionForward(e));
        return m;
    }

    @Transactional
    public ValoracionForwardDTO create(ValoracionForwardDTO dto) {
        ValoracionForward e = new ValoracionForward();
        apply(dto, e);
        rules.onValoracionForward(e, true);
        e = repo.save(e);
        audit.log("CREAR", "ValoracionForward", e.getId());
        return toDto(e);
    }

    @Transactional
    public ValoracionForwardDTO update(Long id, ValoracionForwardDTO dto) {
        ValoracionForward e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onValoracionForward(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "ValoracionForward", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "ValoracionForward", id);
    }

    private ValoracionForward get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("ValoracionForward", id));
    }

    private void apply(ValoracionForwardDTO dto, ValoracionForward e) {
        e.setFecha(dto.getFecha());
        e.setTrm(dto.getTrm());
        e.setValorMercado(dto.getValorMercado());
        if (dto.getForwardId() == null) throw new BusinessException("REQ", "Forward");
        e.setForward(parentRepo.findById(dto.getForwardId()).orElseThrow(() -> new NotFoundException("Forward", dto.getForwardId())));
    }

    private ValoracionForwardDTO toDto(ValoracionForward e) {
        ValoracionForwardDTO d = mapper.map(e, ValoracionForwardDTO.class);
        if (e.getForward() != null) d.setForwardId(e.getForward().getId());
        return d;
    }
}
