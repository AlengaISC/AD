package com.dam.ad.persistencia;

import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class GestorJson {

    /**
     * Lee el mapa especificado en la ruta y devuelve un JsonObject parseado de él.
     * 
     * @param ruta {@code Path} del archivo {@code mapa.json}.
     * @return
     */
    public static JsonObject leerMapa(Path ruta) {
        try (FileReader reader = new FileReader(ruta.toString(), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            return null;
        }
    }
}
