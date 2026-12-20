package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.Filial;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FilialRepository extends JpaRepository<Filial, Long> {
}
