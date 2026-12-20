package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.Exposicion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExposicionRepository extends JpaRepository<Exposicion, Long> {
    List<Exposicion> findByFilialId(Long id);
}
