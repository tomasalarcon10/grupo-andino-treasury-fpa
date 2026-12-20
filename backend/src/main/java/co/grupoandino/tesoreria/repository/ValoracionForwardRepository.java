package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.ValoracionForward;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ValoracionForwardRepository extends JpaRepository<ValoracionForward, Long> {
    List<ValoracionForward> findByForwardId(Long id);
}
