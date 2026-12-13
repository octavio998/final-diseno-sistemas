package com.musica.strategy;

import com.musica.model.Cancion;
import java.util.List;

/**
 * TEMA: Patrón Strategy (comportamiento).
 *
 * Define una familia de algoritmos intercambiables detrás de una misma
 * interfaz. Acá cada "algoritmo" es una forma distinta de buscar canciones
 * (por nombre, por letra). Quien las usa no sabe cuál está ejecutando:
 * solo llama a buscar(). Agregar una búsqueda nueva = crear una clase nueva,
 * sin modificar el resto (principio Open/Closed de SOLID).
 */
public interface EstrategiaBusqueda {

    List<Cancion> buscar(String texto);
}
