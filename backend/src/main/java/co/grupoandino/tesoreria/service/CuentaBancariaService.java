package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.CuentaBancariaDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.CuentaBancaria;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CuentaBancariaService {
    private final CuentaBancariaRepository repo;
    private final FilialRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CuentaBancariaService(CuentaBancariaRepository repo, FilialRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CuentaBancariaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CuentaBancariaDTO> findByParent(Long parentId) {
        return repo.findByFilialId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CuentaBancariaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCuentaBancaria(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        CuentaBancaria e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Banco", e.getBanco());
        m.put("Número", e.getNumero());
        m.put("Moneda", e.getMoneda());
        m.put("Saldo", e.getSaldo());
        m.putAll(rules.calcCuentaBancaria(e));
        return m;
    }

    @Transactional
    public CuentaBancariaDTO create(CuentaBancariaDTO dto) {
        CuentaBancaria e = new CuentaBancaria();
        apply(dto, e);
        rules.onCuentaBancaria(e, true);
        e = repo.save(e);
        audit.log("CREAR", "CuentaBancaria", e.getId());
        return toDto(e);
    }

    @Transactional
    public CuentaBancariaDTO update(Long id, CuentaBancariaDTO dto) {
        CuentaBancaria e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCuentaBancaria(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "CuentaBancaria", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "CuentaBancaria", id);
    }

    private CuentaBancaria get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("CuentaBancaria", id));
    }

    private void apply(CuentaBancariaDTO dto, CuentaBancaria e) {
        e.setBanco(dto.getBanco());
        e.setNumero(dto.getNumero());
        Opciones.validar("Moneda", dto.getMoneda(), "COP", "USD");
        e.setMoneda(dto.getMoneda());
        e.setSaldo(dto.getSaldo());
        e.setLogoBanco(dto.getLogoBanco());
        if (dto.getFilialId() == null) throw new BusinessException("REQ", "Filial");
        e.setFilial(parentRepo.findById(dto.getFilialId()).orElseThrow(() -> new NotFoundException("Filial", dto.getFilialId())));
    }

    private CuentaBancariaDTO toDto(CuentaBancaria e) {
        CuentaBancariaDTO d = mapper.map(e, CuentaBancariaDTO.class);
        if (e.getFilial() != null) d.setFilialId(e.getFilial().getId());
        return d;
    }
}
