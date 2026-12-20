package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.FlujoCajaDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.FlujoCaja;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class FlujoCajaService {
    private final FlujoCajaRepository repo;
    private final ProyeccionCajaRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public FlujoCajaService(FlujoCajaRepository repo, ProyeccionCajaRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<FlujoCajaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<FlujoCajaDTO> findByParent(Long parentId) {
        return repo.findByProyeccionCajaId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public FlujoCajaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcFlujoCaja(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        FlujoCaja e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Tipo", e.getTipo());
        m.put("Semana (1-13)", e.getSemana());
        m.put("Valor", e.getValor());
        m.put("Probabilidad", e.getProbabilidad());
        m.putAll(rules.calcFlujoCaja(e));
        return m;
    }

    @Transactional
    public FlujoCajaDTO create(FlujoCajaDTO dto) {
        FlujoCaja e = new FlujoCaja();
        apply(dto, e);
        rules.onFlujoCaja(e, true);
        e = repo.save(e);
        audit.log("CREAR", "FlujoCaja", e.getId());
        return toDto(e);
    }

    @Transactional
    public FlujoCajaDTO update(Long id, FlujoCajaDTO dto) {
        FlujoCaja e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onFlujoCaja(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "FlujoCaja", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "FlujoCaja", id);
    }

    private FlujoCaja get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("FlujoCaja", id));
    }

    private void apply(FlujoCajaDTO dto, FlujoCaja e) {
        Opciones.validar("Tipo", dto.getTipo(), "cobro de cliente", "pago a proveedor", "n\u00f3mina", "impuestos", "servicio de deuda");
        e.setTipo(dto.getTipo());
        e.setSemana(dto.getSemana());
        e.setValor(dto.getValor());
        e.setProbabilidad(dto.getProbabilidad());
        if (dto.getProyeccionCajaId() == null) throw new BusinessException("REQ", "ProyeccionCaja");
        e.setProyeccionCaja(parentRepo.findById(dto.getProyeccionCajaId()).orElseThrow(() -> new NotFoundException("ProyeccionCaja", dto.getProyeccionCajaId())));
    }

    private FlujoCajaDTO toDto(FlujoCaja e) {
        FlujoCajaDTO d = mapper.map(e, FlujoCajaDTO.class);
        if (e.getProyeccionCaja() != null) d.setProyeccionCajaId(e.getProyeccionCaja().getId());
        return d;
    }
}
