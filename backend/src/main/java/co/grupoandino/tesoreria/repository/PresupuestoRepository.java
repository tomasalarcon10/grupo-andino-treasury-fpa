package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.Presupuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PresupuestoRepository extends JpaRepository<Presupuesto, Long> {
    List<Presupuesto> findByFilialId(Long id);
}
