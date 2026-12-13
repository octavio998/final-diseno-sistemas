package com.musica.controller;

import com.musica.dto.PuntuarRequest;
import com.musica.model.Cancion;
import com.musica.service.CancionService;
import com.musica.template.PuntuacionCancionService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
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
    private final PuntuacionCancionService puntuacionCancionService;

    public CancionController(CancionService cancionService,
                             PuntuacionCancionService puntuacionCancionService) {
        this.cancionService = cancionService;
        this.puntuacionCancionService = puntuacionCancionService;
    }

    // POST /canciones  -> crea una canción
    // TEMA: @RequestBody toma el JSON del cuerpo de la petición y lo convierte
    // en objeto. @Valid dispara las validaciones (@NotBlank, @NotNull) de Cancion.
    @PostMapping
    public Cancion crear(@Valid @RequestBody Cancion cancion) {
        return cancionService.crear(cancion);
    }

    // GET /canciones/buscar?tipo=nombre&texto=love
    // GET /canciones/buscar?tipo=letra&texto=corazon
    // TEMA: @RequestParam toma los parámetros que vienen después del "?" en la URL.
    // Esta ruta va antes de "/{id}" para que "buscar" no se confunda con un id.
    @GetMapping("/buscar")
    public List<Cancion> buscar(@RequestParam String tipo, @RequestParam String texto) {
        return cancionService.buscar(tipo, texto);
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

    // POST /canciones/5/puntuar   cuerpo: { "usuarioId": 1, "valor": 4.5 }
    // @Valid comprueba que el valor esté entre 0 y 5 (ver PuntuarRequest).
    @PostMapping("/{id}/puntuar")
    @ResponseStatus(HttpStatus.CREATED)
    public void puntuar(@PathVariable Long id, @Valid @RequestBody PuntuarRequest request) {
        puntuacionCancionService.puntuar(request.usuarioId(), id, request.valor());
    }
}
