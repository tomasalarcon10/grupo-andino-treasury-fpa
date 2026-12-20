package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.EjecucionMensual;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EjecucionMensualRepository extends JpaRepository<EjecucionMensual, Long> {
    List<EjecucionMensual> findByLineaPresupuestoId(Long id);
}
