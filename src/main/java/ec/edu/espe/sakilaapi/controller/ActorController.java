package ec.edu.espe.sakilaapi.controller;

import ec.edu.espe.sakilaapi.entity.Actor;
import ec.edu.espe.sakilaapi.service.ActorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/actores")
@Tag(name = "Actores", description = "Operaciones CRUD para la gestión de actores")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    @GetMapping
    @Operation(summary = "Listar todos los actores")
    public List<Actor> listarTodos() {
        return actorService.listarTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar actor por identificador")
    public Actor buscarPorId(@PathVariable Short id) {
        return actorService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Registrar un nuevo actor")
    public ResponseEntity<Actor> guardar(@RequestBody Actor actor) {
        Actor nuevoActor = actorService.guardar(actor);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoActor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un actor existente")
    public ResponseEntity<Actor> actualizar(@PathVariable Short id, @RequestBody Actor actor) {
        Actor actorActualizado = actorService.actualizar(id, actor);
        return ResponseEntity.ok(actorActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un actor por identificador")
    public ResponseEntity<Void> eliminar(@PathVariable Short id) {
        actorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar actores por coincidencia parcial en el apellido")
    public List<Actor> buscarPorApellido(@RequestParam String apellido) {
        return actorService.buscarPorApellido(apellido);
    }
}
