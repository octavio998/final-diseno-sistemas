package com.musica.service;

import com.musica.model.Artista;
import com.musica.model.Disco;
import com.musica.model.Genero;
import com.musica.repository.ArtistaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * TEMA: Arquitectura en capas (capa Service) para los Artistas.
 */
@Service
public class ArtistaService {

    private final ArtistaRepository artistaRepository;
    private final DiscoService discoService;

    public ArtistaService(ArtistaRepository artistaRepository, DiscoService discoService) {
        this.artistaRepository = artistaRepository;
        this.discoService = discoService;
    }

    // Requerimiento: crear un artista
    public Artista crear(Artista artista) {
        artista.setId(null);
        // El JSON solo trae los ids de los discos. TEMA: Java Streams (mapeo):
        // cambiamos cada uno por el disco completo guardado en la base.
        // Si algún id no existe, buscarPorId responde 404.
        List<Disco> discos = artista.getDiscos().stream()
                .map(disco -> discoService.buscarPorId(disco.getId()))
                .collect(Collectors.toList());
        artista.setDiscos(discos);
        return artistaRepository.save(artista);
    }

    // Requerimiento: retornar un artista por ID (404 si no existe)
    public Artista buscarPorId(Long id) {
        return artistaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe el artista con id " + id));
    }

    // Requerimiento: artistas que implementan un género específico
    public List<Artista> buscarPorGenero(Genero genero) {
        return artistaRepository.findByGenerosContaining(genero);
    }

    // Requerimiento: artistas de una determinada nacionalidad (país de origen)
    public List<Artista> buscarPorNacionalidad(String pais) {
        return artistaRepository.findByPaisOrigenIgnoreCase(pais);
    }

    // Requerimiento: artistas de una determinada edad
    // TEMA: Java Streams. Pasamos la lista por un "tubo" de operaciones:
    //   stream()  -> abre el flujo de datos
    //   filter()  -> deja solo los que cumplen la condición (filtrado)
    //   toList()  -> junta el resultado en una lista
    public List<Artista> buscarPorEdad(int edad) {
        return artistaRepository.findAll().stream()
                .filter(artista -> artista.getEdad() == edad)
                .toList();
    }

    // Requerimiento: artistas con menos de una determinada cantidad de canciones
    // TEMA: Java Streams (filtrado, mapeo y reducción).
    // Las canciones de un artista son las de todos sus discos:
    //   mapToInt() -> transforma cada disco en su cantidad de canciones (mapeo)
    //   sum()      -> suma todas las cantidades en un solo número (reducción)
    public List<Artista> buscarConMenosCanciones(int cantidad) {
        return artistaRepository.findAll().stream()
                .filter(artista -> contarCanciones(artista) < cantidad)
                .toList();
    }

    // Auxiliar: cuenta las canciones de todos los discos del artista
    private int contarCanciones(Artista artista) {
        return artista.getDiscos().stream()
                .mapToInt(disco -> disco.getCanciones().size())
                .sum();
    }
}
