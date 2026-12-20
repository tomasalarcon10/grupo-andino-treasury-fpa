package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.ProyeccionCaja;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProyeccionCajaRepository extends JpaRepository<ProyeccionCaja, Long> {
    List<ProyeccionCaja> findByFilialId(Long id);
}
