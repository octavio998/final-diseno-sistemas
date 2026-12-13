package com.musica.controller;

import com.musica.model.Artista;
import com.musica.model.Genero;
import com.musica.service.ArtistaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * TEMA: API RESTful - capa Controller para Artistas.
 * Todas las rutas empiezan con /artistas.
 */
@RestController
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaService artistaService;

    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    // POST /artistas  (el JSON puede traer "discos":[{"id":1}])
    @PostMapping
    public Artista crear(@Valid @RequestBody Artista artista) {
        return artistaService.crear(artista);
    }

    // GET /artistas/2
    @GetMapping("/{id}")
    public Artista buscarPorId(@PathVariable Long id) {
        return artistaService.buscarPorId(id);
    }

    // GET /artistas/genero?genero=JAZZ
    @GetMapping("/genero")
    public List<Artista> buscarPorGenero(@RequestParam Genero genero) {
        return artistaService.buscarPorGenero(genero);
    }

    // GET /artistas/nacionalidad?pais=Argentina
    @GetMapping("/nacionalidad")
    public List<Artista> buscarPorNacionalidad(@RequestParam String pais) {
        return artistaService.buscarPorNacionalidad(pais);
    }

    // GET /artistas/edad?edad=45
    @GetMapping("/edad")
    public List<Artista> buscarPorEdad(@RequestParam int edad) {
        return artistaService.buscarPorEdad(edad);
    }

    // GET /artistas/menos-canciones?cantidad=10
    @GetMapping("/menos-canciones")
    public List<Artista> buscarConMenosCanciones(@RequestParam int cantidad) {
        return artistaService.buscarConMenosCanciones(cantidad);
    }
}
