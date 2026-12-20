package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.PrestamoIntercompania;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrestamoIntercompaniaRepository extends JpaRepository<PrestamoIntercompania, Long> {
    List<PrestamoIntercompania> findByFilialId(Long id);
}
