package com.musica.repository;

import com.musica.model.Cancion;
import com.musica.model.PuntajeCancion;
import com.musica.model.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** TEMA: Spring Data JPA - consultas por nombre de método sobre una relación. */
public interface PuntajeCancionRepository extends JpaRepository<PuntajeCancion, Long> {

    // Todos los puntajes que dio un usuario
    List<PuntajeCancion> findByUsuario(Usuario usuario);

    // El puntaje de un usuario a una canción puntual (si ya la había puntuado)
    Optional<PuntajeCancion> findByUsuarioAndCancion(Usuario usuario, Cancion cancion);
}
