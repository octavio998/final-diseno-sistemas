package com.musica.repository;

import com.musica.model.Disco;
import com.musica.model.Genero;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * TEMA: Spring Data JPA - consultas personalizadas por nombre de método.
 */
public interface DiscoRepository extends JpaRepository<Disco, Long> {

    // Nombre total o parcial, sin importar mayúsculas
    List<Disco> findByNombreContainingIgnoreCase(String texto);

    // Discos cuya colección de géneros contiene el género pedido
    List<Disco> findByGenerosContaining(Genero genero);

    // Discos lanzados en una fecha exacta
    List<Disco> findByFechaLanzamiento(LocalDate fecha);
}
