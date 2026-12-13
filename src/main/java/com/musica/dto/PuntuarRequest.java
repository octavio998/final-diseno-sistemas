package com.musica.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

/**
 * TEMA: Validación de datos de entrada.
 *
 * Datos que llegan en el cuerpo (JSON) al puntuar: qué usuario puntúa y con
 * qué valor. Es un "record": una clase inmutable compacta para transportar
 * datos (Java genera constructor y getters solos).
 *
 * Ejemplo de JSON: { "usuarioId": 1, "valor": 4.5 }
 */
public record PuntuarRequest(

        @NotNull(message = "El usuarioId es obligatorio")
        Long usuarioId,

        // El puntaje debe estar entre 0 y 5 (los dos valores incluidos)
        @DecimalMin(value = "0.0", message = "El puntaje mínimo es 0")
        @DecimalMax(value = "5.0", message = "El puntaje máximo es 5")
        double valor) {
}
