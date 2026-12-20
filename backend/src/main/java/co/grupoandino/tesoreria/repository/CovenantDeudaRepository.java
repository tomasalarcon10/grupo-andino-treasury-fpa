package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.CovenantDeuda;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CovenantDeudaRepository extends JpaRepository<CovenantDeuda, Long> {
    List<CovenantDeuda> findByCreditoBancarioId(Long id);
}
