package com.musica.controller;

import com.musica.dto.PuntuarRequest;
import com.musica.model.Disco;
import com.musica.model.Genero;
import com.musica.service.DiscoService;
import com.musica.template.PuntuacionDiscoService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * TEMA: API RESTful - capa Controller para Discos.
 * Todas las rutas empiezan con /discos.
 */
@RestController
@RequestMapping("/discos")
public class DiscoController {

    private final DiscoService discoService;
    private final PuntuacionDiscoService puntuacionDiscoService;

    public DiscoController(DiscoService discoService,
                           PuntuacionDiscoService puntuacionDiscoService) {
        this.discoService = discoService;
        this.puntuacionDiscoService = puntuacionDiscoService;
    }

    // POST /discos  (el JSON puede traer "canciones":[{"id":1},{"id":2}])
    @PostMapping
    public Disco crear(@Valid @RequestBody Disco disco) {
        return discoService.crear(disco);
    }

    // GET /discos/3
    @GetMapping("/{id}")
    public Disco buscarPorId(@PathVariable Long id) {
        return discoService.buscarPorId(id);
    }

    // GET /discos/buscar/nombre?texto=dark
    @GetMapping("/buscar/nombre")
    public List<Disco> buscarPorNombre(@RequestParam String texto) {
        return discoService.buscarPorNombre(texto);
    }

    // GET /discos/buscar/genero?genero=ROCK
    // Spring convierte el texto "ROCK" al enum Genero automáticamente.
    @GetMapping("/buscar/genero")
    public List<Disco> buscarPorGenero(@RequestParam Genero genero) {
        return discoService.buscarPorGenero(genero);
    }

    // GET /discos/buscar/fecha?fecha=1973-03-01
    // @DateTimeFormat indica que la fecha llega con formato año-mes-día.
    @GetMapping("/buscar/fecha")
    public List<Disco> buscarPorFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return discoService.buscarPorFecha(fecha);
    }

    // GET /discos/3/promedio  -> promedio de los puntajes del disco
    @GetMapping("/{id}/promedio")
    public double promedio(@PathVariable Long id) {
        return discoService.calcularPromedio(id);
    }

    // POST /discos/3/puntuar   cuerpo: { "usuarioId": 1, "valor": 4.5 }
    @PostMapping("/{id}/puntuar")
    @ResponseStatus(HttpStatus.CREATED)
    public void puntuar(@PathVariable Long id, @Valid @RequestBody PuntuarRequest request) {
        puntuacionDiscoService.puntuar(request.usuarioId(), id, request.valor());
    }
}
