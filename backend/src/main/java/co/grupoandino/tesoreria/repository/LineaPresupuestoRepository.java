package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.LineaPresupuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LineaPresupuestoRepository extends JpaRepository<LineaPresupuesto, Long> {
    List<LineaPresupuesto> findByPresupuestoId(Long id);
}
