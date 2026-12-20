package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.CuotaDeudaDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.CuotaDeuda;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CuotaDeudaService {
    private final CuotaDeudaRepository repo;
    private final CreditoBancarioRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CuotaDeudaService(CuotaDeudaRepository repo, CreditoBancarioRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CuotaDeudaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CuotaDeudaDTO> findByParent(Long parentId) {
        return repo.findByCreditoBancarioId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CuotaDeudaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCuotaDeuda(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        CuotaDeuda e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Número", e.getNumero());
        m.put("Fecha", e.getFecha());
        m.put("Capital", e.getCapital());
        m.put("Interés", e.getInteres());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcCuotaDeuda(e));
        return m;
    }

    @Transactional
    public CuotaDeudaDTO create(CuotaDeudaDTO dto) {
        CuotaDeuda e = new CuotaDeuda();
        apply(dto, e);
        rules.onCuotaDeuda(e, true);
        e = repo.save(e);
        audit.log("CREAR", "CuotaDeuda", e.getId());
        return toDto(e);
    }

    @Transactional
    public CuotaDeudaDTO update(Long id, CuotaDeudaDTO dto) {
        CuotaDeuda e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCuotaDeuda(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "CuotaDeuda", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "CuotaDeuda", id);
    }

    private CuotaDeuda get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("CuotaDeuda", id));
    }

    private void apply(CuotaDeudaDTO dto, CuotaDeuda e) {
        e.setNumero(dto.getNumero());
        e.setFecha(dto.getFecha());
        e.setCapital(dto.getCapital());
        e.setInteres(dto.getInteres());
        Opciones.validar("Estado", dto.getEstado(), "pagada", "pendiente");
        e.setEstado(dto.getEstado());
        if (dto.getCreditoBancarioId() == null) throw new BusinessException("REQ", "CreditoBancario");
        e.setCreditoBancario(parentRepo.findById(dto.getCreditoBancarioId()).orElseThrow(() -> new NotFoundException("CreditoBancario", dto.getCreditoBancarioId())));
    }

    private CuotaDeudaDTO toDto(CuotaDeuda e) {
        CuotaDeudaDTO d = mapper.map(e, CuotaDeudaDTO.class);
        if (e.getCreditoBancario() != null) d.setCreditoBancarioId(e.getCreditoBancario().getId());
        return d;
    }
}
