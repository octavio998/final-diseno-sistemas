package com.musica.service;

import com.musica.model.Cancion;
import com.musica.repository.CancionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * TEMA: Arquitectura en capas (capa Service).
 *
 * El Service contiene la lógica del negocio. El Controller le pide cosas a
 * él, y él se las pide al Repository. Así cada capa tiene una sola tarea.
 */
@Service
public class CancionService {

    // Inyección de dependencias: Spring nos entrega el repositorio ya creado
    private final CancionRepository cancionRepository;

    public CancionService(CancionRepository cancionRepository) {
        this.cancionRepository = cancionRepository;
    }

    // Requerimiento: crear una canción
    public Cancion crear(Cancion cancion) {
        // Nos aseguramos de que sea una canción nueva (sin id)
        cancion.setId(null);
        return cancionRepository.save(cancion);
    }

    // Requerimiento: buscar una canción por ID
    public Cancion buscarPorId(Long id) {
        // Si no existe respondemos 404 (Not Found)
        return cancionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe la canción con id " + id));
    }

    // Requerimiento: modificar una canción
    public Cancion modificar(Long id, Cancion datosNuevos) {
        // Buscamos la existente (falla con 404 si no está) y le cambiamos los datos
        Cancion cancion = buscarPorId(id);
        cancion.setNombre(datosNuevos.getNombre());
        cancion.setLetra(datosNuevos.getLetra());
        cancion.setGenero(datosNuevos.getGenero());
        // save() con un id existente hace un UPDATE
        return cancionRepository.save(cancion);
    }
}
