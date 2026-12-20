package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.ProveedorDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.Proveedor;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProveedorService {
    private final ProveedorRepository repo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ProveedorService(ProveedorRepository repo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ProveedorDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ProveedorDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcProveedor(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Proveedor e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Razón social", e.getRazonSocial());
        m.put("NIT", e.getNit());
        m.put("Banco", e.getBanco());
        m.put("Cuenta registrada", e.getCuentaBancaria());
        m.put("Último cambio de cuenta", e.getFechaCambioCuenta());
        m.put("Condición de pago (días)", e.getCondicionPagoDias());
        m.put("Calificación", e.getCalificacion());
        m.putAll(rules.calcProveedor(e));
        return m;
    }

    @Transactional
    public ProveedorDTO create(ProveedorDTO dto) {
        Proveedor e = new Proveedor();
        apply(dto, e);
        rules.onProveedor(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Proveedor", e.getId());
        return toDto(e);
    }

    @Transactional
    public ProveedorDTO update(Long id, ProveedorDTO dto) {
        Proveedor e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onProveedor(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Proveedor", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Proveedor", id);
    }

    private Proveedor get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Proveedor", id));
    }

    private void apply(ProveedorDTO dto, Proveedor e) {
        e.setRazonSocial(dto.getRazonSocial());
        e.setNit(dto.getNit());
        e.setLogo(dto.getLogo());
        e.setBanco(dto.getBanco());
        e.setCuentaBancaria(dto.getCuentaBancaria());
        e.setFechaCambioCuenta(dto.getFechaCambioCuenta());
        e.setCondicionPagoDias(dto.getCondicionPagoDias());
        Opciones.validar("Calificación", dto.getCalificacion(), "A", "B", "C");
        e.setCalificacion(dto.getCalificacion());
    }

    private ProveedorDTO toDto(Proveedor e) {
        ProveedorDTO d = mapper.map(e, ProveedorDTO.class);
        return d;
    }
}
