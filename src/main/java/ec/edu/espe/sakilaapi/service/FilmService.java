package ec.edu.espe.sakilaapi.service;

import ec.edu.espe.sakilaapi.entity.Film;
import ec.edu.espe.sakilaapi.repository.FilmRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FilmService {

    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public List<Film> listarTodas() {
        return filmRepository.findAll();
    }

    public Film buscarPorId(Short id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("La película no existe"));
    }

    public List<Film> buscarPorTitulo(String titulo) {
        return filmRepository.findByTitleContainingIgnoreCase(titulo);
    }
}
