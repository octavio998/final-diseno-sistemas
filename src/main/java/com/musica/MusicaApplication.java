package com.musica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * TEMA: Spring Boot (punto de entrada de la aplicación).
 *
 * @SpringBootApplication activa la configuración automática de Spring y
 * escanea este paquete (com.musica) y sus subpaquetes buscando
 * controllers, services, repositories y entidades.
 */
@SpringBootApplication
public class MusicaApplication {

    public static void main(String[] args) {
        // Arranca el servidor web embebido y toda la aplicación
        SpringApplication.run(MusicaApplication.class, args);
    }
}
