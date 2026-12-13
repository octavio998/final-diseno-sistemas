package com.musica.repository;

import com.musica.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/** TEMA: capa Repository. Alcanza con los métodos que trae JpaRepository. */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
