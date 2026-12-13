package com.musica.repository;

import com.musica.model.Artista;
import com.musica.model.Genero;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * TEMA: Spring Data JPA - consultas personalizadas por nombre de método.
 */
public interface ArtistaRepository extends JpaRepository<Artista, Long> {

    // Artistas cuya colección de géneros contiene el género pedido
    List<Artista> findByGenerosContaining(Genero genero);

    // Artistas de un país de origen, sin importar mayúsculas
    List<Artista> findByPaisOrigenIgnoreCase(String pais);
}
