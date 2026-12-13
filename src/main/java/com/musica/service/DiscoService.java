package com.musica.service;

import com.musica.model.Disco;
import com.musica.model.Genero;
import com.musica.repository.DiscoRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * TEMA: Arquitectura en capas (capa Service) para los Discos.
 */
@Service
public class DiscoService {

    private final DiscoRepository discoRepository;

    public DiscoService(DiscoRepository discoRepository) {
        this.discoRepository = discoRepository;
    }

    // Requerimiento: crear un disco
    public Disco crear(Disco disco) {
        disco.setId(null);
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
}
