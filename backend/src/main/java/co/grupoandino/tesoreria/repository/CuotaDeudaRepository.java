package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.CuotaDeuda;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CuotaDeudaRepository extends JpaRepository<CuotaDeuda, Long> {
    List<CuotaDeuda> findByCreditoBancarioId(Long id);
}
