package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.ForwardDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.Forward;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ForwardService {
    private final ForwardRepository repo;
    private final ExposicionRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ForwardService(ForwardRepository repo, ExposicionRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ForwardDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ForwardDTO> findByParent(Long parentId) {
        return repo.findByExposicionId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ForwardDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcForward(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Forward e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Banco", e.getBanco());
        m.put("Nominal (USD)", e.getNominalUsd());
        m.put("Tasa pactada (COP/USD)", e.getTasaPactada());
        m.put("Fecha de vencimiento", e.getFechaVencimiento());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcForward(e));
        return m;
    }

    @Transactional
    public ForwardDTO create(ForwardDTO dto) {
        Forward e = new Forward();
        apply(dto, e);
        rules.onForward(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Forward", e.getId());
        return toDto(e);
    }

    @Transactional
    public ForwardDTO update(Long id, ForwardDTO dto) {
        Forward e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onForward(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Forward", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Forward", id);
    }

    private Forward get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Forward", id));
    }

    private void apply(ForwardDTO dto, Forward e) {
        e.setBanco(dto.getBanco());
        e.setNominalUsd(dto.getNominalUsd());
        e.setTasaPactada(dto.getTasaPactada());
        e.setFechaVencimiento(dto.getFechaVencimiento());
        Opciones.validar("Estado", dto.getEstado(), "activo", "liquidado");
        e.setEstado(dto.getEstado());
        e.setLogoBanco(dto.getLogoBanco());
        if (dto.getExposicionId() == null) throw new BusinessException("REQ", "Exposicion");
        e.setExposicion(parentRepo.findById(dto.getExposicionId()).orElseThrow(() -> new NotFoundException("Exposicion", dto.getExposicionId())));
    }

    private ForwardDTO toDto(Forward e) {
        ForwardDTO d = mapper.map(e, ForwardDTO.class);
        if (e.getExposicion() != null) d.setExposicionId(e.getExposicion().getId());
        return d;
    }
}
