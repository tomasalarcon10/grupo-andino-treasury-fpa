package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.FacturaPorPagar;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FacturaPorPagarRepository extends JpaRepository<FacturaPorPagar, Long> {
    List<FacturaPorPagar> findByProveedorId(Long id);
}
