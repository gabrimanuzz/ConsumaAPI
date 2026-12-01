package org.example;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private final String urlBase = "https://pokeapi.co/api/v2/";
    private final HttpClient client;
    private final Gson gson;

    private static API instance = null;
    private API() {
        client = HttpClient.newHttpClient();
        gson = new Gson();
    }

    public static API getInstance() {
        if (instance == null)
            instance = new API();
        return instance;
    }

    public Pokemon getPokemonByName(String name) throws IOException, InterruptedException {
        String query = name.trim().toLowerCase();

        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(urlBase + "pokemon/" + query))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 404) {
            return null;
        }
        if (response.statusCode() != 200)
            throw new IOException("Errore " +  response.statusCode());

        return gson.fromJson(response.body(), Pokemon.class);
    }

    public Type getTypeById(int id) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(urlBase + "type/" + id))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200)
            throw new IOException("Errore " +  response.statusCode());

        Gson gson = new Gson();

        return gson.fromJson(response.body(), Type.class);
    }
}
