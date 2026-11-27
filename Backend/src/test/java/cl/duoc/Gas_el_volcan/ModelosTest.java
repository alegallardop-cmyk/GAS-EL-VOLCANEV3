package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Locale;

import org.junit.jupiter.api.Test;

import cl.duoc.Gas_el_volcan.model.Cliente;
import cl.duoc.Gas_el_volcan.model.Producto;
import cl.duoc.Gas_el_volcan.model.Venta;
import net.datafaker.Faker;

public class ModelosTest {

    private final Faker faker = new Faker(Locale.forLanguageTag("es"));

    @Test
    void registrarProducto() {
        Producto producto = new Producto();
        int kilos = faker.number().numberBetween(5, 45);
        int precio = faker.number().numberBetween(9000, 60000);

        producto.setNombre("Cilindro de gas " + kilos + " kg");
        producto.setDescripcion(faker.lorem().sentence());
        producto.setKilos(kilos);
        producto.setPrecio(precio);
        producto.setCategoria("Residencial");

        assertNotNull(producto);
        assertNotNull(producto.getNombre());
        assertEquals(kilos, producto.getKilos());
        assertTrue(producto.getPrecio() > 0);
    }

    @Test
    void registrarCliente() {
        Cliente cliente = new Cliente();

        cliente.setNombre(faker.name().firstName());
        cliente.setApellido(faker.name().lastName());
        cliente.setCorreo(faker.internet().emailAddress());
        cliente.setDireccion(faker.address().streetAddress());
        cliente.setComuna("Chillán");
        cliente.setTipoCliente("Residencial");

        assertNotNull(cliente);
        assertNotNull(cliente.getNombre());
        assertTrue(cliente.getCorreo().contains("@"));
        assertEquals("Chillán", cliente.getComuna());
    }

    @Test
    void registrarVenta() {
        Venta venta = new Venta();
        int cantidad = faker.number().numberBetween(1, 5);
        int precio = 16990;

        venta.setFecha(LocalDate.now());
        venta.setClienteId(1L);
        venta.setProductoId(2L);
        venta.setCantidad(cantidad);
        venta.setTotal(cantidad * precio);
        venta.setMedioPago("Efectivo al recibir");

        assertNotNull(venta);
        assertEquals(cantidad * precio, venta.getTotal());
        assertEquals(LocalDate.now(), venta.getFecha());
    }
}
