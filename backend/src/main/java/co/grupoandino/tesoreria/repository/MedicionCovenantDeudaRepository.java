package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.MedicionCovenantDeuda;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicionCovenantDeudaRepository extends JpaRepository<MedicionCovenantDeuda, Long> {
    List<MedicionCovenantDeuda> findByCovenantDeudaId(Long id);
}
