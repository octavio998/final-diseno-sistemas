package com.musica.repository;

import com.musica.model.Cancion;
import com.musica.model.Genero;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * TEMA: Arquitectura en capas (capa Repository) + Spring Data JPA.
 *
 * Al extender JpaRepository<Cancion, Long> Spring genera la implementación
 * sola y nos da gratis save(), findById(), findAll(), deleteById(), etc.
 *
 * TEMA: Consultas personalizadas. Spring arma la consulta SQL leyendo el
 * NOMBRE del método (query methods):
 *   findBy + Nombre + Containing + IgnoreCase
 *   => WHERE LOWER(nombre) LIKE LOWER('%texto%')
 */
public interface CancionRepository extends JpaRepository<Cancion, Long> {

    // Búsqueda parcial o total por nombre, sin importar mayúsculas/minúsculas
    List<Cancion> findByNombreContainingIgnoreCase(String texto);

    // Búsqueda parcial o total dentro de la letra, sin importar mayúsculas
    List<Cancion> findByLetraContainingIgnoreCase(String texto);

    // Canciones de un género (se usará en las recomendaciones)
    List<Cancion> findByGenero(Genero genero);
}
