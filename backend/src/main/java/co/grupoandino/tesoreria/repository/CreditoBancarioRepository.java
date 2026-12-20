package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.CreditoBancario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CreditoBancarioRepository extends JpaRepository<CreditoBancario, Long> {
    List<CreditoBancario> findByFilialId(Long id);
}
