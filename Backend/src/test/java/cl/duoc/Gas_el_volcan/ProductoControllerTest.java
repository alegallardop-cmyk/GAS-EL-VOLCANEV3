package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import cl.duoc.Gas_el_volcan.controller.ProductoController;
import cl.duoc.Gas_el_volcan.model.Producto;
import cl.duoc.Gas_el_volcan.service.ProductoService;

@ExtendWith(MockitoExtension.class)
public class ProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private ProductoController productoController;

    private Producto crearProducto() {
        return new Producto(1L, "Cilindro de gas 45 kg", "Para uso industrial", 45, 59990, "Comercial", "Calderas");
    }

    @Test
    void guardarProductoResponde201() {
        Producto producto = crearProducto();
        when(productoService.guardar(producto)).thenReturn(producto);

        ResponseEntity<Producto> respuesta = productoController.guardar(producto);

        assertEquals(201, respuesta.getStatusCode().value());
        assertEquals("Cilindro de gas 45 kg", respuesta.getBody().getNombre());
    }

    @Test
    void buscarProductoInexistenteResponde404() {
        when(productoService.buscarPorId(99L)).thenReturn(null);

        assertEquals(404, productoController.buscarPorId(99L).getStatusCode().value());
    }

    @Test
    void actualizarProductoExistenteResponde200() {
        Producto producto = crearProducto();
        when(productoService.actualizar(1L, producto)).thenReturn(producto);

        ResponseEntity<Producto> respuesta = productoController.actualizar(1L, producto);

        assertEquals(200, respuesta.getStatusCode().value());
    }

    @Test
    void actualizarProductoInexistenteResponde404() {
        Producto producto = crearProducto();
        when(productoService.actualizar(99L, producto)).thenReturn(null);

        assertEquals(404, productoController.actualizar(99L, producto).getStatusCode().value());
    }

    @Test
    void eliminarProductoExistenteResponde204() {
        when(productoService.buscarPorId(1L)).thenReturn(crearProducto());

        ResponseEntity<Void> respuesta = productoController.eliminar(1L);

        assertEquals(204, respuesta.getStatusCode().value());
        verify(productoService).eliminar(1L);
    }

    @Test
    void eliminarProductoInexistenteResponde404() {
        when(productoService.buscarPorId(99L)).thenReturn(null);

        ResponseEntity<Void> respuesta = productoController.eliminar(99L);

        assertEquals(404, respuesta.getStatusCode().value());
        verify(productoService, never()).eliminar(99L);
    }
}
