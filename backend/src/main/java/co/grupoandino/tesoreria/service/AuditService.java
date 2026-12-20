package co.grupoandino.tesoreria.service;

import co.grupoandino.tesoreria.model.RegistroAuditoria;
import co.grupoandino.tesoreria.repository.RegistroAuditoriaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/** Writes one audit record per create, update or delete (same transaction as the change). */
@Service
public class AuditService {
    private final RegistroAuditoriaRepository repo;

    public AuditService(RegistroAuditoriaRepository repo) {
        this.repo = repo;
    }

    public void log(String accion, String entidad, Long id) {
        repo.save(new RegistroAuditoria(accion, entidad, id));
    }

    public List<RegistroAuditoria> ultimos() {
        return repo.findTop100ByOrderByIdDesc();
    }
}
