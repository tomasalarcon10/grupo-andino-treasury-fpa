package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.FacturaPorPagarDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.FacturaPorPagar;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class FacturaPorPagarService {
    private final FacturaPorPagarRepository repo;
    private final ProveedorRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public FacturaPorPagarService(FacturaPorPagarRepository repo, ProveedorRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<FacturaPorPagarDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<FacturaPorPagarDTO> findByParent(Long parentId) {
        return repo.findByProveedorId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public FacturaPorPagarDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcFacturaPorPagar(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        FacturaPorPagar e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Número", e.getNumero());
        m.put("Filial", e.getFilial());
        m.put("Fecha", e.getFecha());
        m.put("Valor", e.getValor());
        m.put("Vencimiento", e.getVencimiento());
        m.put("Fecha de pago", e.getFechaPago());
        m.put("Estado", e.getEstado());
        m.put("Lote", e.getLote());
        m.putAll(rules.calcFacturaPorPagar(e));
        return m;
    }

    @Transactional
    public FacturaPorPagarDTO create(FacturaPorPagarDTO dto) {
        FacturaPorPagar e = new FacturaPorPagar();
        apply(dto, e);
        rules.onFacturaPorPagar(e, true);
        e = repo.save(e);
        audit.log("CREAR", "FacturaPorPagar", e.getId());
        return toDto(e);
    }

    @Transactional
    public FacturaPorPagarDTO update(Long id, FacturaPorPagarDTO dto) {
        FacturaPorPagar e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onFacturaPorPagar(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "FacturaPorPagar", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "FacturaPorPagar", id);
    }

    private FacturaPorPagar get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("FacturaPorPagar", id));
    }

    private void apply(FacturaPorPagarDTO dto, FacturaPorPagar e) {
        e.setNumero(dto.getNumero());
        Opciones.validar("Filial", dto.getFilial(), "Andino Alimentos", "Andino Log\u00edstica", "Andino Retail", "Andino Inmobiliaria", "Andino Comercializadora");
        e.setFilial(dto.getFilial());
        e.setFecha(dto.getFecha());
        e.setValor(dto.getValor());
        e.setVencimiento(dto.getVencimiento());
        e.setFechaPago(dto.getFechaPago());
        Opciones.validar("Estado", dto.getEstado(), "pagada", "pendiente", "en lote");
        e.setEstado(dto.getEstado());
        e.setLote(dto.getLote());
        if (dto.getProveedorId() == null) throw new BusinessException("REQ", "Proveedor");
        e.setProveedor(parentRepo.findById(dto.getProveedorId()).orElseThrow(() -> new NotFoundException("Proveedor", dto.getProveedorId())));
    }

    private FacturaPorPagarDTO toDto(FacturaPorPagar e) {
        FacturaPorPagarDTO d = mapper.map(e, FacturaPorPagarDTO.class);
        if (e.getProveedor() != null) d.setProveedorId(e.getProveedor().getId());
        return d;
    }
}
