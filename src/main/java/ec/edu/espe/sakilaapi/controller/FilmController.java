package ec.edu.espe.sakilaapi.controller;

import ec.edu.espe.sakilaapi.entity.Film;
import ec.edu.espe.sakilaapi.service.FilmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/peliculas")
@Tag(name = "Películas", description = "Operaciones de consulta sobre películas")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las películas")
    public List<Film> listarTodas() {
        return filmService.listarTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar película por identificador")
    public Film buscarPorId(@PathVariable Short id) {
        return filmService.buscarPorId(id);
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar películas por coincidencia parcial en el título")
    public List<Film> buscarPorTitulo(@RequestParam String titulo) {
        return filmService.buscarPorTitulo(titulo);
    }
}
