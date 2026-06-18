package ec.edu.espe.sakilaapi.service;

import ec.edu.espe.sakilaapi.entity.Actor;
import ec.edu.espe.sakilaapi.repository.ActorRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public List<Actor> listarTodos() {
        return actorRepository.findAll();
    }

    public Actor buscarPorId(Short id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El actor no existe"));
    }

    public Actor guardar(Actor actor) {
        validarActor(actor);
        actor.setLastUpdate(LocalDateTime.now());
        return actorRepository.save(actor);
    }

    public Actor actualizar(Short id, Actor actorActualizado) {
        Actor actorExistente = actorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El actor no existe"));

        validarActor(actorActualizado);

        actorExistente.setFirstName(actorActualizado.getFirstName().toUpperCase());
        actorExistente.setLastName(actorActualizado.getLastName().toUpperCase());
        actorExistente.setLastUpdate(LocalDateTime.now());

        return actorRepository.save(actorExistente);
    }

    public void eliminar(Short id) {
        if (!actorRepository.existsById(id)) {
            throw new RuntimeException("El actor no existe");
        }
        actorRepository.deleteById(id);
    }

    public List<Actor> buscarPorApellido(String apellido) {
        return actorRepository.findByLastNameContainingIgnoreCase(apellido);
    }

    private void validarActor(Actor actor) {
        if (actor.getFirstName() == null || actor.getFirstName().trim().isEmpty()) {
            throw new RuntimeException("El nombre del actor no puede estar vacío");
        }
        if (actor.getLastName() == null || actor.getLastName().trim().isEmpty()) {
            throw new RuntimeException("El apellido del actor no puede estar vacío");
        }
    }
}
