package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.dto.FilialDTO;
import co.grupoandino.tesoreria.exception.*;
import co.grupoandino.tesoreria.model.Filial;
import co.grupoandino.tesoreria.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class FilialService {
    private final FilialRepository repo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public FilialService(FilialRepository repo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<FilialDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public FilialDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcFilial(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Filial e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre", e.getNombre());
        m.put("NIT", e.getNit());
        m.put("Sector", e.getSector());
        m.put("Moneda funcional", e.getMonedaFuncional());
        m.put("Gerente financiero", e.getGerenteFinanciero());
        m.put("Caja mínima de seguridad", e.getCajaMinima());
        m.putAll(rules.calcFilial(e));
        return m;
    }

    @Transactional
    public FilialDTO create(FilialDTO dto) {
        Filial e = new Filial();
        apply(dto, e);
        rules.onFilial(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Filial", e.getId());
        return toDto(e);
    }

    @Transactional
    public FilialDTO update(Long id, FilialDTO dto) {
        Filial e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onFilial(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Filial", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Filial", id);
    }

    private Filial get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Filial", id));
    }

    private void apply(FilialDTO dto, Filial e) {
        e.setNombre(dto.getNombre());
        e.setNit(dto.getNit());
        e.setLogo(dto.getLogo());
        Opciones.validar("Sector", dto.getSector(), "alimentos", "log\u00edstica", "retail", "inmobiliaria", "comercializadora");
        e.setSector(dto.getSector());
        Opciones.validar("Moneda funcional", dto.getMonedaFuncional(), "COP", "USD");
        e.setMonedaFuncional(dto.getMonedaFuncional());
        e.setGerenteFinanciero(dto.getGerenteFinanciero());
        e.setCajaMinima(dto.getCajaMinima());
    }

    private FilialDTO toDto(Filial e) {
        FilialDTO d = mapper.map(e, FilialDTO.class);
        return d;
    }
}
