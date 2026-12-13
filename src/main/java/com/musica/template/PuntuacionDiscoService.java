package com.musica.template;

import com.musica.model.Disco;
import com.musica.model.PuntajeDisco;
import com.musica.model.Usuario;
import com.musica.observer.ObservadorPuntaje;
import com.musica.repository.PuntajeDiscoRepository;
import com.musica.service.DiscoService;
import com.musica.service.UsuarioService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * TEMA: Template Method (clase hija) + Generalización (herencia).
 * Completa el paso "guardar" para puntuar DISCOS y además usa el HOOK
 * alFinalizar() para informar el nuevo promedio.
 */
@Service
public class PuntuacionDiscoService extends PuntuacionTemplate {

    private final DiscoService discoService;
    private final PuntajeDiscoRepository puntajeDiscoRepository;

    public PuntuacionDiscoService(UsuarioService usuarioService,
                                  List<ObservadorPuntaje> observadores,
                                  DiscoService discoService,
                                  PuntajeDiscoRepository puntajeDiscoRepository) {
        super(usuarioService, observadores);
        this.discoService = discoService;
        this.puntajeDiscoRepository = puntajeDiscoRepository;
    }

    @Override
    protected String guardar(Usuario usuario, Long discoId, double valor) {
        Disco disco = discoService.buscarPorId(discoId);

        // Si el usuario ya había puntuado este disco se actualiza; si no, se crea
        PuntajeDisco puntaje = puntajeDiscoRepository
                .findByUsuarioAndDisco(usuario, disco)
                .orElse(new PuntajeDisco(usuario, disco, valor));
        puntaje.setValor(valor);
        puntajeDiscoRepository.save(puntaje);

        return "el disco '" + disco.getNombre() + "'";
    }

    // Sobrescribimos el hook: después de puntuar mostramos el promedio actualizado
    @Override
    protected void alFinalizar(Long discoId) {
        System.out.println("[Disco] Nuevo promedio del disco " + discoId + ": "
                + discoService.calcularPromedio(discoId));
    }
}
