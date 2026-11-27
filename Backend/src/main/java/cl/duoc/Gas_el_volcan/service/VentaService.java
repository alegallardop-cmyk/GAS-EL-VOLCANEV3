package cl.duoc.Gas_el_volcan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.duoc.Gas_el_volcan.model.Venta;
import cl.duoc.Gas_el_volcan.repository.VentaRepository;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;

    public VentaService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    public List<Venta> obtenerTodos() {
        return ventaRepository.findAll();
    }

    public Venta buscarPorId(Long id) {
        return ventaRepository.findById(id).orElse(null);
    }

    public Venta guardar(Venta venta) {
        venta.setId(null);
        return ventaRepository.save(venta);
    }

    public Venta actualizar(Long id, Venta venta) {
        Venta ventaExistente = ventaRepository.findById(id).orElse(null);
        if (ventaExistente == null) {
            return null;
        }
        ventaExistente.setFecha(venta.getFecha());
        ventaExistente.setClienteId(venta.getClienteId());
        ventaExistente.setProductoId(venta.getProductoId());
        ventaExistente.setCantidad(venta.getCantidad());
        ventaExistente.setTotal(venta.getTotal());
        ventaExistente.setMedioPago(venta.getMedioPago());
        ventaExistente.setDireccion(venta.getDireccion());
        ventaExistente.setComuna(venta.getComuna());
        ventaExistente.setHorario(venta.getHorario());
        return ventaRepository.save(ventaExistente);
    }

    public void eliminar(Long id) {
        ventaRepository.deleteById(id);
    }
}
