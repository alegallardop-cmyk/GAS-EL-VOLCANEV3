package cl.duoc.Gas_el_volcan.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.ArrayList;
import java.util.List;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.Gas_el_volcan.model.Producto;
import cl.duoc.Gas_el_volcan.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Productos", description = "Operaciones relacionadas con la gestión de cilindros de gas")
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @Operation(summary = "Obtiene todos los registros de productos", description = "Retorna la lista completa de productos con sus enlaces HATEOAS")
    @GetMapping
    public CollectionModel<EntityModel<Producto>> obtenerTodos() {
        List<EntityModel<Producto>> lista = new ArrayList<>();
        for (Producto producto : productoService.obtenerTodos()) {
            EntityModel<Producto> model = EntityModel.of(producto);
            model.add(linkTo(methodOn(ProductoController.class).buscarPorId(producto.getId())).withSelfRel());
            lista.add(model);
        }
        return CollectionModel.of(lista, linkTo(methodOn(ProductoController.class).obtenerTodos()).withSelfRel());
    }

    @Operation(summary = "Obtiene un producto por su identificador", description = "Retorna el producto según su ID con sus enlaces HATEOAS")
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Producto>> buscarPorId(@PathVariable Long id) {
        Producto producto = productoService.buscarPorId(id);
        if (producto == null) {
            return ResponseEntity.notFound().build();
        }
        EntityModel<Producto> model = EntityModel.of(producto);
        model.add(linkTo(methodOn(ProductoController.class).buscarPorId(id)).withSelfRel());
        model.add(linkTo(methodOn(ProductoController.class).obtenerTodos()).withRel("todos-los-productos"));
        return ResponseEntity.ok(model);
    }

    @Operation(summary = "Registra un producto nuevo", description = "Crea un producto nuevo en la base de datos")
    @PostMapping
    public ResponseEntity<Producto> guardar(@RequestBody Producto producto) {
        Producto nuevo = productoService.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @Operation(summary = "Actualiza un producto existente", description = "Modifica los datos de un producto según su ID")
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        Producto actualizado = productoService.actualizar(id, producto);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @Operation(summary = "Elimina un producto", description = "Elimina un producto de la base de datos según su ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (productoService.buscarPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
