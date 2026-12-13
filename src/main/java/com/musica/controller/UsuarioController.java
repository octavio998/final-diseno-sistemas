package com.musica.controller;

import com.musica.model.Cancion;
import com.musica.model.Usuario;
import com.musica.service.RecomendacionService;
import com.musica.service.UsuarioService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** TEMA: API RESTful - capa Controller para Usuarios (rutas /usuarios). */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final RecomendacionService recomendacionService;

    public UsuarioController(UsuarioService usuarioService,
                             RecomendacionService recomendacionService) {
        this.usuarioService = usuarioService;
        this.recomendacionService = recomendacionService;
    }

    // POST /usuarios
    @PostMapping
    public Usuario crear(@Valid @RequestBody Usuario usuario) {
        return usuarioService.crear(usuario);
    }

    // GET /usuarios/1
    @GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }

    // GET /usuarios/1/recomendaciones
    // Canciones del mismo género que las que le gustan al usuario (puntaje >= 3.5)
    @GetMapping("/{id}/recomendaciones")
    public List<Cancion> recomendaciones(@PathVariable Long id) {
        return recomendacionService.recomendar(id);
    }
}
