package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Locale;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.duoc.Gas_el_volcan.model.Producto;
import cl.duoc.Gas_el_volcan.repository.ProductoRepository;
import cl.duoc.Gas_el_volcan.service.ProductoService;
import net.datafaker.Faker;

@ExtendWith(MockitoExtension.class)
public class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private final Faker faker = new Faker(Locale.forLanguageTag("es"));

    private Producto crearProducto() {
        return new Producto(1L, "Cilindro de gas 11 kg", faker.lorem().sentence(), 11, 16990, "Residencial", "Cocinas y calefont");
    }

    @Test
    void guardarProducto() {
        Producto producto = crearProducto();
        when(productoRepository.save(producto)).thenReturn(producto);

        Producto guardado = productoService.guardar(producto);

        assertNotNull(guardado);
        assertEquals("Cilindro de gas 11 kg", guardado.getNombre());
    }

    @Test
    void buscarProductoQueNoExiste() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        Producto resultado = productoService.buscarPorId(99L);

        assertNull(resultado);
    }

    @Test
    void actualizarProducto() {
        Producto existente = crearProducto();
        Producto cambios = new Producto(null, "Cilindro de gas 11 kg", "Nueva descripción", 11, 17990, "Residencial", "Cocinas y calefont");
        when(productoRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(productoRepository.save(any(Producto.class))).thenReturn(existente);

        Producto actualizado = productoService.actualizar(1L, cambios);

        assertEquals(17990, actualizado.getPrecio());
        assertEquals("Nueva descripción", actualizado.getDescripcion());
    }

    @Test
    void eliminarProducto() {
        productoService.eliminar(1L);

        verify(productoRepository).deleteById(1L);
    }
}
