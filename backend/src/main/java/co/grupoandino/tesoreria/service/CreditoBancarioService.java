package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.CreditoBancarioDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.CreditoBancario;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CreditoBancarioService {
    private final CreditoBancarioRepository repo;
    private final FilialRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CreditoBancarioService(CreditoBancarioRepository repo, FilialRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CreditoBancarioDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CreditoBancarioDTO> findByParent(Long parentId) {
        return repo.findByFilialId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CreditoBancarioDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCreditoBancario(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        CreditoBancario e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Entidad", e.getEntidad());
        m.put("Monto", e.getMonto());
        m.put("Tipo de tasa", e.getTipoTasa());
        m.put("Spread", e.getSpread());
        m.put("Tasa fija", e.getTasaFija());
        m.put("Plazo (meses)", e.getPlazoMeses());
        m.put("Amortización", e.getAmortizacion());
        m.putAll(rules.calcCreditoBancario(e));
        return m;
    }

    @Transactional
    public CreditoBancarioDTO create(CreditoBancarioDTO dto) {
        CreditoBancario e = new CreditoBancario();
        apply(dto, e);
        rules.onCreditoBancario(e, true);
        e = repo.save(e);
        audit.log("CREAR", "CreditoBancario", e.getId());
        return toDto(e);
    }

    @Transactional
    public CreditoBancarioDTO update(Long id, CreditoBancarioDTO dto) {
        CreditoBancario e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCreditoBancario(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "CreditoBancario", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "CreditoBancario", id);
    }

    private CreditoBancario get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("CreditoBancario", id));
    }

    private void apply(CreditoBancarioDTO dto, CreditoBancario e) {
        e.setEntidad(dto.getEntidad());
        e.setMonto(dto.getMonto());
        Opciones.validar("Tipo de tasa", dto.getTipoTasa(), "IBR + spread", "fija");
        e.setTipoTasa(dto.getTipoTasa());
        e.setSpread(dto.getSpread());
        e.setTasaFija(dto.getTasaFija());
        e.setPlazoMeses(dto.getPlazoMeses());
        Opciones.validar("Amortización", dto.getAmortizacion(), "francesa", "bullet", "capital constante");
        e.setAmortizacion(dto.getAmortizacion());
        e.setSoporte(dto.getSoporte());
        if (dto.getFilialId() == null) throw new BusinessException("REQ", "Filial");
        e.setFilial(parentRepo.findById(dto.getFilialId()).orElseThrow(() -> new NotFoundException("Filial", dto.getFilialId())));
    }

    private CreditoBancarioDTO toDto(CreditoBancario e) {
        CreditoBancarioDTO d = mapper.map(e, CreditoBancarioDTO.class);
        if (e.getFilial() != null) d.setFilialId(e.getFilial().getId());
        return d;
    }
}
