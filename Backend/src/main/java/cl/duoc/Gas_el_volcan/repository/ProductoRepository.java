package cl.duoc.Gas_el_volcan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.Gas_el_volcan.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
