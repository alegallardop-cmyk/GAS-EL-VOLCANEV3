package cl.duoc.Gas_el_volcan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.Gas_el_volcan.model.Venta;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
}
