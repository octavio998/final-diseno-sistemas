package com.musica.template;

import com.musica.model.Cancion;
import com.musica.model.PuntajeCancion;
import com.musica.model.Usuario;
import com.musica.observer.ObservadorPuntaje;
import com.musica.repository.PuntajeCancionRepository;
import com.musica.service.CancionService;
import com.musica.service.UsuarioService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * TEMA: Template Method (clase hija) + Generalización (herencia).
 * Completa el paso "guardar" para puntuar CANCIONES. Hereda el resto.
 */
@Service
public class PuntuacionCancionService extends PuntuacionTemplate {

    private final CancionService cancionService;
    private final PuntajeCancionRepository puntajeCancionRepository;

    public PuntuacionCancionService(UsuarioService usuarioService,
                                    List<ObservadorPuntaje> observadores,
                                    CancionService cancionService,
                                    PuntajeCancionRepository puntajeCancionRepository) {
        super(usuarioService, observadores);   // llama al constructor de la clase padre
        this.cancionService = cancionService;
        this.puntajeCancionRepository = puntajeCancionRepository;
    }

    @Override
    protected String guardar(Usuario usuario, Long cancionId, double valor) {
        Cancion cancion = cancionService.buscarPorId(cancionId);

        // Si el usuario ya había puntuado esta canción se actualiza su puntaje;
        // si no, se crea uno nuevo. Así cada usuario cuenta una sola vez.
        PuntajeCancion puntaje = puntajeCancionRepository
                .findByUsuarioAndCancion(usuario, cancion)
                .orElse(new PuntajeCancion(usuario, cancion, valor));
        puntaje.setValor(valor);
        puntajeCancionRepository.save(puntaje);

        return "la canción '" + cancion.getNombre() + "'";
    }
}
