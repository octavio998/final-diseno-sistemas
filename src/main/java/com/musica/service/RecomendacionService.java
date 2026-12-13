package com.musica.service;

import com.musica.config.Configuracion;
import com.musica.model.Cancion;
import com.musica.model.Genero;
import com.musica.model.PuntajeCancion;
import com.musica.model.Usuario;
import com.musica.repository.CancionRepository;
import com.musica.repository.PuntajeCancionRepository;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Requerimiento del final: dado un usuario, devolver canciones del mismo
 * género que las canciones que le gustan.
 * "Le gusta" = el usuario la puntuó con 3.5 o más (umbral del Singleton).
 */
@Service
public class RecomendacionService {

    private final UsuarioService usuarioService;
    private final PuntajeCancionRepository puntajeCancionRepository;
    private final CancionRepository cancionRepository;

    public RecomendacionService(UsuarioService usuarioService,
                                PuntajeCancionRepository puntajeCancionRepository,
                                CancionRepository cancionRepository) {
        this.usuarioService = usuarioService;
        this.puntajeCancionRepository = puntajeCancionRepository;
        this.cancionRepository = cancionRepository;
    }

    // TEMA: Java Streams (filtrado, mapeo y reducción a un conjunto).
    public List<Cancion> recomendar(Long usuarioId) {
        Usuario usuario = usuarioService.buscarPorId(usuarioId);
        double umbral = Configuracion.getInstancia().getUmbralMeGusta();

        // Paso 1 - Canciones que le gustan: sus puntajes >= umbral
        List<Cancion> meGustan = puntajeCancionRepository.findByUsuario(usuario).stream()
                .filter(puntaje -> puntaje.getValor() >= umbral)   // filtrado
                .map(PuntajeCancion::getCancion)                   // mapeo: puntaje -> canción
                .toList();

        // Paso 2 - Géneros de esas canciones (Set: sin repetidos)
        Set<Genero> generos = meGustan.stream()
                .map(Cancion::getGenero)                           // mapeo: canción -> género
                .collect(Collectors.toSet());                      // reducción a un conjunto

        // Paso 3 - Canciones de esos géneros, sin repetir las que ya le gustan
        return cancionRepository.findAll().stream()
                .filter(cancion -> generos.contains(cancion.getGenero()))
                .filter(cancion -> !meGustan.contains(cancion))
                .toList();
    }
}
