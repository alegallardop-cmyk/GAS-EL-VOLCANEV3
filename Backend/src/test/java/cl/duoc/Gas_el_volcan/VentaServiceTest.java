package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.duoc.Gas_el_volcan.model.Venta;
import cl.duoc.Gas_el_volcan.repository.VentaRepository;
import cl.duoc.Gas_el_volcan.service.VentaService;

@ExtendWith(MockitoExtension.class)
public class VentaServiceTest {

    @Mock
    private VentaRepository ventaRepository;

    @InjectMocks
    private VentaService ventaService;

    private Venta crearVenta(Long id) {
        Venta venta = new Venta();
        venta.setId(id);
        venta.setFecha(LocalDate.now());
        venta.setClienteId(1L);
        venta.setProductoId(2L);
        venta.setCantidad(2);
        venta.setTotal(33980);
        venta.setMedioPago("Efectivo al recibir");
        venta.setDireccion("Calle Arauco 456");
        venta.setComuna("Chillán Viejo");
        venta.setHorario("Mañana (9:00 a 13:00)");
        return venta;
    }

    @Test
    void obtenerTodasLasVentas() {
        when(ventaRepository.findAll()).thenReturn(List.of(crearVenta(1L), crearVenta(2L)));

        List<Venta> ventas = ventaService.obtenerTodos();

        assertEquals(2, ventas.size());
    }

    @Test
    void guardarVentaIgnoraElIdRecibido() {
        Venta venta = crearVenta(0L);
        when(ventaRepository.save(venta)).thenReturn(venta);

        Venta guardada = ventaService.guardar(venta);

        assertNull(guardada.getId());
        assertEquals("Chillán Viejo", guardada.getComuna());
    }

    @Test
    void buscarVentaQueNoExiste() {
        when(ventaRepository.findById(99L)).thenReturn(Optional.empty());

        Venta resultado = ventaService.buscarPorId(99L);

        assertNull(resultado);
    }

    @Test
    void actualizarVentaCambiaElDespacho() {
        Venta existente = crearVenta(1L);
        Venta cambios = crearVenta(null);
        cambios.setComuna("Bulnes");
        cambios.setHorario("Tarde (14:00 a 19:00)");
        when(ventaRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(ventaRepository.save(any(Venta.class))).thenReturn(existente);

        Venta actualizada = ventaService.actualizar(1L, cambios);

        assertEquals("Bulnes", actualizada.getComuna());
        assertEquals("Tarde (14:00 a 19:00)", actualizada.getHorario());
    }

    @Test
    void actualizarVentaQueNoExisteDevuelveNull() {
        when(ventaRepository.findById(99L)).thenReturn(Optional.empty());

        Venta resultado = ventaService.actualizar(99L, crearVenta(null));

        assertNull(resultado);
        verify(ventaRepository, never()).save(any(Venta.class));
    }

    @Test
    void eliminarVenta() {
        ventaService.eliminar(1L);

        verify(ventaRepository).deleteById(1L);
    }
}
