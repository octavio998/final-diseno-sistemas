package com.musica.repository;

import com.musica.model.Disco;
import com.musica.model.PuntajeDisco;
import com.musica.model.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** TEMA: Spring Data JPA - consultas por nombre de método sobre una relación. */
public interface PuntajeDiscoRepository extends JpaRepository<PuntajeDisco, Long> {

    // Todos los puntajes que recibió un disco (para calcular su promedio)
    List<PuntajeDisco> findByDisco(Disco disco);

    // El puntaje de un usuario a un disco puntual (si ya lo había puntuado)
    Optional<PuntajeDisco> findByUsuarioAndDisco(Usuario usuario, Disco disco);
}
