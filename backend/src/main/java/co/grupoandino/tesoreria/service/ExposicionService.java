package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.ExposicionDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.Exposicion;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExposicionService {
    private final ExposicionRepository repo;
    private final FilialRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ExposicionService(ExposicionRepository repo, FilialRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ExposicionDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ExposicionDTO> findByParent(Long parentId) {
        return repo.findByFilialId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ExposicionDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcExposicion(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Exposicion e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Descripción", e.getDescripcion());
        m.put("Proveedor del exterior", e.getProveedorExterior());
        m.put("Valor (USD)", e.getValorUsd());
        m.put("Fecha de pago", e.getFechaPago());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcExposicion(e));
        return m;
    }

    @Transactional
    public ExposicionDTO create(ExposicionDTO dto) {
        Exposicion e = new Exposicion();
        apply(dto, e);
        rules.onExposicion(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Exposicion", e.getId());
        return toDto(e);
    }

    @Transactional
    public ExposicionDTO update(Long id, ExposicionDTO dto) {
        Exposicion e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onExposicion(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Exposicion", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Exposicion", id);
    }

    private Exposicion get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Exposicion", id));
    }

    private void apply(ExposicionDTO dto, Exposicion e) {
        e.setDescripcion(dto.getDescripcion());
        e.setProveedorExterior(dto.getProveedorExterior());
        e.setValorUsd(dto.getValorUsd());
        e.setFechaPago(dto.getFechaPago());
        Opciones.validar("Estado", dto.getEstado(), "abierta", "pagada");
        e.setEstado(dto.getEstado());
        if (dto.getFilialId() == null) throw new BusinessException("REQ", "Filial");
        e.setFilial(parentRepo.findById(dto.getFilialId()).orElseThrow(() -> new NotFoundException("Filial", dto.getFilialId())));
    }

    private ExposicionDTO toDto(Exposicion e) {
        ExposicionDTO d = mapper.map(e, ExposicionDTO.class);
        if (e.getFilial() != null) d.setFilialId(e.getFilial().getId());
        return d;
    }
}
