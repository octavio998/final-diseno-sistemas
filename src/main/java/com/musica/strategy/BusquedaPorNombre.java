package com.musica.strategy;

import com.musica.model.Cancion;
import com.musica.repository.CancionRepository;
import java.util.List;
import org.springframework.stereotype.Component;

/**
 * Strategy concreta: busca el texto dentro del NOMBRE de la canción
 * (coincidencia parcial o total, sin distinguir mayúsculas).
 */
@Component
public class BusquedaPorNombre implements EstrategiaBusqueda {

    private final CancionRepository cancionRepository;

    public BusquedaPorNombre(CancionRepository cancionRepository) {
        this.cancionRepository = cancionRepository;
    }

    @Override
    public List<Cancion> buscar(String texto) {
        return cancionRepository.findByNombreContainingIgnoreCase(texto);
    }
}
