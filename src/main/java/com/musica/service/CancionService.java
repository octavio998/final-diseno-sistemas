package com.musica.service;

import com.musica.model.Cancion;
import com.musica.repository.CancionRepository;
import com.musica.strategy.BusquedaPorLetra;
import com.musica.strategy.BusquedaPorNombre;
import com.musica.strategy.EstrategiaBusqueda;
import java.util.List;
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

    // Las estrategias de búsqueda (patrón Strategy)
    private final BusquedaPorNombre busquedaPorNombre;
    private final BusquedaPorLetra busquedaPorLetra;

    public CancionService(CancionRepository cancionRepository,
                          BusquedaPorNombre busquedaPorNombre,
                          BusquedaPorLetra busquedaPorLetra) {
        this.cancionRepository = cancionRepository;
        this.busquedaPorNombre = busquedaPorNombre;
        this.busquedaPorLetra = busquedaPorLetra;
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

    // Requerimientos: buscar por nombre o por letra (parcial o total)
    // TEMA: Strategy. Elegimos la estrategia según el "tipo" pedido y luego
    // la usamos sin importar cuál sea: estrategia.buscar(texto).
    public List<Cancion> buscar(String tipo, String texto) {
        EstrategiaBusqueda estrategia;
        if (tipo.equalsIgnoreCase("nombre")) {
            estrategia = busquedaPorNombre;
        } else if (tipo.equalsIgnoreCase("letra")) {
            estrategia = busquedaPorLetra;
        } else {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El tipo de búsqueda debe ser 'nombre' o 'letra'");
        }
        return estrategia.buscar(texto);
    }
}
