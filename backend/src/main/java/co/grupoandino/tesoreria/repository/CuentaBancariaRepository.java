package co.grupoandino.tesoreria.repository;

import co.grupoandino.tesoreria.model.CuentaBancaria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CuentaBancariaRepository extends JpaRepository<CuentaBancaria, Long> {
    List<CuentaBancaria> findByFilialId(Long id);
}
