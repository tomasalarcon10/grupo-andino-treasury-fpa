package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.Forward;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ForwardRepository extends JpaRepository<Forward, Long> {
    List<Forward> findByExposicionId(Long id);
}
