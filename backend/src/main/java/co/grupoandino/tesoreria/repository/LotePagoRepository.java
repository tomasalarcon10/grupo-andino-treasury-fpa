package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.LotePago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LotePagoRepository extends JpaRepository<LotePago, Long> {
}
