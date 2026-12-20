package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.FlujoCaja;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FlujoCajaRepository extends JpaRepository<FlujoCaja, Long> {
    List<FlujoCaja> findByProyeccionCajaId(Long id);
}
