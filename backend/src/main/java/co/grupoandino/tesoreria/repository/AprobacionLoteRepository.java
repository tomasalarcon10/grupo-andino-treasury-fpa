package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.AprobacionLote;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AprobacionLoteRepository extends JpaRepository<AprobacionLote, Long> {
    List<AprobacionLote> findByLotePagoId(Long id);
}
