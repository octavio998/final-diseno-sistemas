package com.musica.controller;

import com.musica.model.Cancion;
import com.musica.service.CancionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TEMA: Construcción de APIs RESTful + capa Controller.
 *
 * El Controller recibe las peticiones HTTP, se las pasa al Service y
 * devuelve la respuesta en JSON. No tiene lógica de negocio.
 *
 * @RestController = clase que atiende peticiones web y responde JSON.
 * @RequestMapping = todas las rutas de esta clase empiezan con /canciones.
 */
@RestController
@RequestMapping("/canciones")
public class CancionController {

    private final CancionService cancionService;

    public CancionController(CancionService cancionService) {
        this.cancionService = cancionService;
    }

    // POST /canciones  -> crea una canción
    // TEMA: @RequestBody toma el JSON del cuerpo de la petición y lo convierte
    // en objeto. @Valid dispara las validaciones (@NotBlank, @NotNull) de Cancion.
    @PostMapping
    public Cancion crear(@Valid @RequestBody Cancion cancion) {
        return cancionService.crear(cancion);
    }

    // GET /canciones/5  -> busca la canción con id 5
    // TEMA: @PathVariable toma el valor que viene dentro de la URL ({id}).
    @GetMapping("/{id}")
    public Cancion buscarPorId(@PathVariable Long id) {
        return cancionService.buscarPorId(id);
    }

    // PUT /canciones/5  -> modifica la canción con id 5
    @PutMapping("/{id}")
    public Cancion modificar(@PathVariable Long id, @Valid @RequestBody Cancion cancion) {
        return cancionService.modificar(id, cancion);
    }
}
