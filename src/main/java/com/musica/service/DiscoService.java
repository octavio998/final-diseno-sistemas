package com.musica.service;

import com.musica.model.Cancion;
import com.musica.model.Disco;
import com.musica.model.Genero;
import com.musica.model.PuntajeDisco;
import com.musica.repository.DiscoRepository;
import com.musica.repository.PuntajeDiscoRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * TEMA: Arquitectura en capas (capa Service) para los Discos.
 */
@Service
public class DiscoService {

    private final DiscoRepository discoRepository;
    private final PuntajeDiscoRepository puntajeDiscoRepository;
    private final CancionService cancionService;

    public DiscoService(DiscoRepository discoRepository,
                        PuntajeDiscoRepository puntajeDiscoRepository,
                        CancionService cancionService) {
        this.discoRepository = discoRepository;
        this.puntajeDiscoRepository = puntajeDiscoRepository;
        this.cancionService = cancionService;
    }

    // Requerimiento: crear un disco
    public Disco crear(Disco disco) {
        disco.setId(null);
        // El JSON solo trae los ids de las canciones. TEMA: Java Streams (mapeo):
        // cambiamos cada una por la canción completa guardada en la base.
        // Si algún id no existe, buscarPorId responde 404.
        List<Cancion> canciones = disco.getCanciones().stream()
                .map(cancion -> cancionService.buscarPorId(cancion.getId()))
                .collect(Collectors.toList());
        disco.setCanciones(canciones);
        return discoRepository.save(disco);
    }

    // Auxiliar: busca un disco por id o responde 404 (también la usa el puntaje)
    public Disco buscarPorId(Long id) {
        return discoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe el disco con id " + id));
    }

    // Requerimiento: buscar por nombre (total o parcial)
    public List<Disco> buscarPorNombre(String texto) {
        return discoRepository.findByNombreContainingIgnoreCase(texto);
    }

    // Requerimiento: buscar por género
    public List<Disco> buscarPorGenero(Genero genero) {
        return discoRepository.findByGenerosContaining(genero);
    }

    // Requerimiento: buscar por fecha de lanzamiento
    public List<Disco> buscarPorFecha(LocalDate fecha) {
        return discoRepository.findByFechaLanzamiento(fecha);
    }

    // Requerimiento del final: promedio de un disco = promedio de los puntajes
    // de todos los usuarios que lo puntuaron (0 si todavía nadie lo puntuó).
    // TEMA: Java Streams (mapeo y reducción).
    //   mapToDouble() -> de cada PuntajeDisco nos quedamos solo con su valor
    //   average()     -> calcula el promedio (devuelve un Optional, porque la
    //                    lista podría estar vacía)
    //   orElse(0)     -> si no hay puntajes, el promedio es 0
    public double calcularPromedio(Long discoId) {
        Disco disco = buscarPorId(discoId);
        return puntajeDiscoRepository.findByDisco(disco).stream()
                .mapToDouble(PuntajeDisco::getValor)
                .average()
                .orElse(0);
    }
}
