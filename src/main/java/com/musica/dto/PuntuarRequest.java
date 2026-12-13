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

        // El puntaje es obligatorio y debe estar entre 0 y 5 (incluidos).
        // Se usa Double (objeto) y no double: si el JSON no trae "valor", queda
        // en null y @NotNull lo rechaza. Un double quedaría en 0 sin avisar.
        @NotNull(message = "El valor es obligatorio")
        @DecimalMin(value = "0.0", message = "El puntaje mínimo es 0")
        @DecimalMax(value = "5.0", message = "El puntaje máximo es 5")
        Double valor) {
}
