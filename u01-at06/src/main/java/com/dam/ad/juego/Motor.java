package com.dam.ad.juego;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.dam.ad.modelo.Partida;
import com.dam.ad.persistencia.GestorJson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class Motor {

    private static Path ruta = Paths.get("datos/mapa.json");

    private static Partida partida;

    private static JsonObject mapa;

    /**
     * Valida el archivo mapa.json almacenado en la ruta "datos/mapa.json" (hard-coded), almacenando cada error y una breve
     * explicación de cada uno.
     * 
     * @return Un {@code ArrayList<String>} con cada error. Vacío si no se han encontrado errores.
     */
    public static ArrayList<String> validarMapa() {
        ArrayList<String> errorList = new ArrayList<>();

        mapa = GestorJson.leerMapa(ruta);
        if (mapa == null) {
            errorList.add("El archivo JSON está mal formado o no pudo ser leído.");
            return errorList;
        }

        // Existen las propiedades titulo, inicio, objetivo y salas.
        if (!mapa.has("titulo")) {
            errorList.add("No se ha encontrado la propiedad \"titulo\".");
        }
        if (!mapa.has("inicio")) {
            errorList.add("No se ha encontrado la propiedad \"inicio\".");
        }
        if (!mapa.has("objetivo")) {
            errorList.add("No se ha encontrado la propiedad \"objetivo\".");
        }
        if (!mapa.has("salas")) {
            errorList.add("No se ha encontrado la propiedad \"salas\".");
        }

        // La sala de inicio existe dentro de salas.
        if (mapa.has("salas") && mapa.has("inicio")) {
            if (!mapa.getAsJsonObject("salas").has(mapa.get("inicio").getAsString())) {
                errorList.add("No se ha encontrado la sala de inicio dentro de \"salas\".");
            }
        }

        // La sala de objetivo existe dentro de salas.
        if (mapa.has("salas") && mapa.has("objetivo")) {
            if (!mapa.getAsJsonObject("salas").has(mapa.get("objetivo").getAsString())) {
                errorList.add("No se ha encontrado la sala de objetivo dentro de \"salas\".");
            }
        }

        // Cada sala tiene descripcion, salidas y objetos
        if (mapa.has("salas")) {
            Set<String> salas = mapa.getAsJsonObject("salas").keySet();

            for (String sala : salas) {
                JsonObject jsonObjectSala = mapa.getAsJsonObject("salas").getAsJsonObject(sala);

                if (!jsonObjectSala.has("descripcion")) {
                    errorList.add("No se ha encontrado descripcion dentro de la sala " + sala);
                }

                if (!jsonObjectSala.has("salidas")) {
                    errorList.add("No se ha encontrado salidas dentro de la sala " + sala);
                }

                if (!jsonObjectSala.has("objetos")) {
                    errorList.add("No se ha encontrado objetos dentro de la sala " + sala);
                }

                // Cada salida lleva a una sala que existe.
                JsonObject jsonObjectSalidas = jsonObjectSala.getAsJsonObject("salidas");
                Set<String> direcciones = jsonObjectSalidas.keySet();

                for (String direccion : direcciones) {
                    String salida = jsonObjectSalidas.get(direccion).getAsString();

                    if (!salas.contains(salida)) {
                        errorList
                                .add("La salida '" + direccion + "' de la sala " + sala + " apunta a la sala '" + salida
                                        + "', que no existe.");
                    }
                }
            }

        }

        return errorList;
    }

    /**
     * Devuelve el título del mapa.
     * 
     * @return {@code String} del título en el mapa.
     */
    public static String getTitulo() {
        if (mapa != null && mapa.has("titulo")) {
            return mapa.get("titulo").getAsString();
        }
        return null;
    }

    /**
     * Devuelve la descripción de la sala indicada.
     * 
     * @param sala {@code String} con el nombre de la sala.
     * 
     * @return Descripción de la sala indicada.
     */
    public static String getdescripcion(String sala) {
        return mapa.getAsJsonObject("salas").getAsJsonObject(sala).get("descripcion").getAsString();
    }

    /**
     * Devuelve la posición inicial del mapa.
     * 
     * @return {@code String} del título en el mapa.
     */
    public static String getPosicionInicial() {
        if (mapa != null && mapa.has("inicio")) {
            return mapa.get("inicio").getAsString();
        }
        return null;
    }

    /**
     * Crea y guarda en la variable estática {
     * 
     * @code partida} el objeto {@code Partida}
     * 
     * @param nombre {@code String} del nombre de la partida.
     */
    public static void crearPartida(String nombre) {
        partida = new Partida(nombre, getPosicionInicial());
    }

    /**
     * Devuelve la descripción, salidas y objetos de la sala actual donde se encuentra el jugador.
     *
     * @return {@code String} con toda la información de la sala.
     */
    public static String mirar() {
        String salaActual = partida.getSalaActual();

        JsonObject salas = mapa.getAsJsonObject("salas");
        if (!salas.has(salaActual)) {
            return "La sala '" + salaActual + "' no existe.\n";
        }

        JsonObject salaObservada = salas.getAsJsonObject(salaActual);
        String resultado = "";

        // Descripción
        if (salaObservada.has("descripcion")) {
            resultado += salaObservada.get("descripcion").getAsString() + "\n";
        }

        // Salidas
        if (salaObservada.has("salidas")) {
            JsonObject salidas = salaObservada.getAsJsonObject("salidas");
            resultado += "Salidas: ";

            for (String direccion : salidas.keySet()) {
                resultado += direccion + " ";
            }

            resultado += "\n";
        }

        // Objetos
        if (salaObservada.has("objetos")) {
            JsonArray objetos = salaObservada.getAsJsonArray("objetos");

            if (objetos.size() > 0) {
                resultado += "Objetos: ";

                for (JsonElement elemento : objetos) {
                    resultado += elemento.getAsString() + " ";
                }

                resultado += "\n";
            }
        }

        return resultado;
    }

    /**
     * Recibe una dirección { norte, sur, este, oeste } y se mueve al jugador. Si no es posible moverse en esa dirección lo
     * indica.
     * 
     * @param direccion {@code String} con la dirección a la que ir. Valores válidos: {@code "norte"}, {@code "sur"},
     *                  {@code "este"}, {@code "oeste"}.
     *
     * @return {@code String} con la descripción de la sala a la que el jugador se ha movido o una indicación de que no hay
     *         salida en esa dirección.
     */
    public static String ir(String direccion) {
        List<String> posiblesDirecciones = List.of("norte", "sur", "este", "oeste");

        if (!posiblesDirecciones.contains(direccion)) {
            return direccion + "No es una dirección válida";
        }

        JsonObject salidas = mapa.getAsJsonObject("salas").getAsJsonObject(partida.getSalaActual()).getAsJsonObject("salidas");

        // Comprobar si la dirección elegida existe para la sala actual.
        if (salidas.has(direccion)) {
            String salaDestino = salidas.get(direccion).getAsString();

            partida.moverse(salaDestino);

            return getdescripcion(salaDestino);
        } else {
            return "No hay salida hacia " + direccion + ".";
        }
    }

}