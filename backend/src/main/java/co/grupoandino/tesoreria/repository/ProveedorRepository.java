package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
}
