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

import cl.duoc.Gas_el_volcan.model.Venta;
import cl.duoc.Gas_el_volcan.service.VentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Ventas", description = "Operaciones relacionadas con la gestión de ventas de cilindros")
@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @Operation(summary = "Obtiene todos los registros de ventas", description = "Retorna la lista completa de ventas con sus enlaces HATEOAS")
    @GetMapping
    public CollectionModel<EntityModel<Venta>> obtenerTodos() {
        List<EntityModel<Venta>> lista = new ArrayList<>();
        for (Venta venta : ventaService.obtenerTodos()) {
            EntityModel<Venta> model = EntityModel.of(venta);
            model.add(linkTo(methodOn(VentaController.class).buscarPorId(venta.getId())).withSelfRel());
            lista.add(model);
        }
        return CollectionModel.of(lista, linkTo(methodOn(VentaController.class).obtenerTodos()).withSelfRel());
    }

    @Operation(summary = "Obtiene una venta por su identificador", description = "Retorna la venta según su ID con sus enlaces HATEOAS")
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Venta>> buscarPorId(@PathVariable Long id) {
        Venta venta = ventaService.buscarPorId(id);
        if (venta == null) {
            return ResponseEntity.notFound().build();
        }
        EntityModel<Venta> model = EntityModel.of(venta);
        model.add(linkTo(methodOn(VentaController.class).buscarPorId(id)).withSelfRel());
        model.add(linkTo(methodOn(VentaController.class).obtenerTodos()).withRel("todos-los-ventas"));
        return ResponseEntity.ok(model);
    }

    @Operation(summary = "Registra una venta nueva", description = "Crea una venta nueva en la base de datos")
    @PostMapping
    public ResponseEntity<Venta> guardar(@RequestBody Venta venta) {
        Venta nuevo = ventaService.guardar(venta);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @Operation(summary = "Actualiza una venta existente", description = "Modifica los datos de una venta según su ID")
    @PutMapping("/{id}")
    public ResponseEntity<Venta> actualizar(@PathVariable Long id, @RequestBody Venta venta) {
        Venta actualizado = ventaService.actualizar(id, venta);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @Operation(summary = "Elimina una venta", description = "Elimina una venta de la base de datos según su ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (ventaService.buscarPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        ventaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
