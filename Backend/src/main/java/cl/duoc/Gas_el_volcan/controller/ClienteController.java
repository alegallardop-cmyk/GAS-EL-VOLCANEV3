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

import cl.duoc.Gas_el_volcan.model.Cliente;
import cl.duoc.Gas_el_volcan.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Clientes", description = "Operaciones relacionadas con la gestión de clientes de la distribuidora")
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @Operation(summary = "Obtiene todos los registros de clientes", description = "Retorna la lista completa de clientes con sus enlaces HATEOAS")
    @GetMapping
    public CollectionModel<EntityModel<Cliente>> obtenerTodos() {
        List<EntityModel<Cliente>> lista = new ArrayList<>();
        for (Cliente cliente : clienteService.obtenerTodos()) {
            EntityModel<Cliente> model = EntityModel.of(cliente);
            model.add(linkTo(methodOn(ClienteController.class).buscarPorId(cliente.getId())).withSelfRel());
            lista.add(model);
        }
        return CollectionModel.of(lista, linkTo(methodOn(ClienteController.class).obtenerTodos()).withSelfRel());
    }

    @Operation(summary = "Obtiene un cliente por su identificador", description = "Retorna el cliente según su ID con sus enlaces HATEOAS")
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Cliente>> buscarPorId(@PathVariable Long id) {
        Cliente cliente = clienteService.buscarPorId(id);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        EntityModel<Cliente> model = EntityModel.of(cliente);
        model.add(linkTo(methodOn(ClienteController.class).buscarPorId(id)).withSelfRel());
        model.add(linkTo(methodOn(ClienteController.class).obtenerTodos()).withRel("todos-los-clientes"));
        return ResponseEntity.ok(model);
    }

    @Operation(summary = "Registra un cliente nuevo", description = "Crea un cliente nuevo en la base de datos")
    @PostMapping
    public ResponseEntity<Cliente> guardar(@RequestBody Cliente cliente) {
        Cliente nuevo = clienteService.guardar(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @Operation(summary = "Actualiza un cliente existente", description = "Modifica los datos de un cliente según su ID")
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        Cliente actualizado = clienteService.actualizar(id, cliente);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @Operation(summary = "Elimina un cliente", description = "Elimina un cliente de la base de datos según su ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (clienteService.buscarPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
