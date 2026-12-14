/*
 * CAPA DE PRESENTACIÓN: funciones que usan todas las pantallas.
 *
 * Las pantallas (HTML + JavaScript) corren en el NAVEGADOR. No tienen lógica de
 * negocio: le piden todo a la API REST (nuestros Controllers) y muestran la
 * respuesta. Spring Boot entrega solo los archivos de la carpeta "static".
 *
 *   Pantalla -> Controller -> Service -> Repository -> base H2
 */

// Los mismos valores que el enum Genero de Java
const GENEROS = ["JAZZ", "BLUES", "ROCK", "ELECTRONICA", "CLASICA", "TANGO"];

// Envía un pedido HTTP a la API y devuelve la respuesta convertida desde JSON.
//   metodo: "GET", "POST" o "PUT"
//   url:    por ejemplo "/canciones/1"
//   cuerpo: objeto a enviar como JSON (lo recibe @RequestBody)
async function pedir(metodo, url, cuerpo) {
    const opciones = { method: metodo, headers: { "Content-Type": "application/json" } };
    if (cuerpo) {
        opciones.body = JSON.stringify(cuerpo);
    }
    const respuesta = await fetch(url, opciones);
    const texto = await respuesta.text();           // puede venir vacío (al puntuar)
    const datos = texto ? JSON.parse(texto) : null;
    if (!respuesta.ok) {                            // códigos 400, 404, 500...
        throw new Error(mensajeDeError(datos, respuesta.status));
    }
    return datos;
}

// Arma un mensaje entendible a partir del JSON de error que devuelve Spring
function mensajeDeError(datos, codigo) {
    if (datos && datos.errors) {                    // fallaron validaciones (@Valid)
        return datos.errors.map(error => error.defaultMessage).join(". ");
    }
    if (datos && datos.message) {                   // ResponseStatusException
        return datos.message;
    }
    return "Error " + codigo;
}

// Conecta un formulario con su acción. Cuando el usuario aprieta el botón se
// ejecuta accion(formulario, resultado); si algo falla, se muestra el error.
function alEnviar(idFormulario, accion) {
    const formulario = document.getElementById(idFormulario);
    const resultado = formulario.querySelector(".resultado");
    formulario.addEventListener("submit", async evento => {
        evento.preventDefault();                    // que la página no se recargue
        resultado.replaceChildren();
        try {
            await accion(formulario, resultado);
        } catch (error) {
            agregarMensaje(resultado, error.message, "error");
        }
    });
}

// Crea un elemento HTML con un texto. Usar textContent (y no innerHTML) evita
// que lo que escribió un usuario se ejecute como código.
function crearElemento(etiqueta, texto) {
    const elemento = document.createElement(etiqueta);
    elemento.textContent = texto;
    return elemento;
}

function agregarMensaje(contenedor, texto, clase) {
    const parrafo = crearElemento("p", texto);
    parrafo.className = clase || "ok";
    contenedor.appendChild(parrafo);
}

// Muestra una lista de objetos, uno por tarjeta.
// "describir" recibe un objeto y devuelve las líneas de texto a mostrar.
function mostrarLista(contenedor, lista, describir) {
    if (lista.length === 0) {
        agregarMensaje(contenedor, "No se encontraron resultados.", "error");
        return;
    }
    lista.forEach(objeto => {
        const tarjeta = document.createElement("div");
        tarjeta.className = "tarjeta";
        describir(objeto).forEach(linea => tarjeta.appendChild(crearElemento("p", linea)));
        contenedor.appendChild(tarjeta);
    });
}

// Cómo se muestra cada objeto del dominio
function describirCancion(cancion) {
    return [
        "#" + cancion.id + " - " + cancion.nombre + " (" + cancion.genero + ")",
        "Letra: " + cancion.letra
    ];
}

function describirDisco(disco) {
    const canciones = disco.canciones.map(cancion => cancion.nombre).join(", ");
    return [
        "#" + disco.id + " - " + disco.nombre + " (" + disco.generos.join(", ") + ")",
        "Lanzamiento: " + disco.fechaLanzamiento,
        "Canciones: " + (canciones || "ninguna")
    ];
}

// Carga las opciones de un <select> de géneros
function cargarGeneros(select) {
    GENEROS.forEach(genero => select.appendChild(new Option(genero, genero)));
}

// Crea casillas para elegir varias opciones. Cada opción es {valor, texto}.
function crearCasillas(contenedor, nombre, opciones) {
    contenedor.querySelectorAll("label, p").forEach(viejo => viejo.remove());
    opciones.forEach(opcion => {
        const casilla = document.createElement("input");
        casilla.type = "checkbox";
        casilla.name = nombre;
        casilla.value = opcion.valor;
        const etiqueta = document.createElement("label");
        etiqueta.append(casilla, " " + opcion.texto);
        contenedor.appendChild(etiqueta);
    });
    if (opciones.length === 0) {
        contenedor.appendChild(crearElemento("p", "Todavía no hay ninguno cargado."));
    }
}

function casillasDeGeneros(contenedor) {
    crearCasillas(contenedor, "generos", GENEROS.map(genero => ({ valor: genero, texto: genero })));
}

// Devuelve los valores de las casillas marcadas
function marcadas(formulario, nombre) {
    return Array.from(formulario.querySelectorAll("input[name='" + nombre + "']:checked"))
        .map(casilla => casilla.value);
}

// Canciones y discos para elegir. Buscar por nombre con texto vacío trae todos.
function todasLasCanciones() {
    return pedir("GET", "/canciones/buscar?tipo=nombre&texto=");
}

function todosLosDiscos() {
    return pedir("GET", "/discos/buscar/nombre?texto=");
}
