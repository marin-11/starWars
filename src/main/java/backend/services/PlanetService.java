package backend.services;

import backend.Helpers;
import backend.HttpClient;
import models.Film;
import models.Person;
import models.Planet;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;

public class PlanetService {
    HttpClient starWarsClient;
    String baseUrl;
    ArrayList<Person> results = new ArrayList<>();

    public PlanetService(HttpClient starWarsClient, String baseUrl) {
        this.starWarsClient = starWarsClient;
        this.baseUrl = Helpers.normalizeBaseURL(baseUrl);
    }

    public Planet getPlanet(int planetId) {
        return getPlanet(starWarsClient.baseURI + baseUrl + planetId);
    }

    public Planet getPlanet(String fullURL) {
        Planet result;
        try {
            fullURL = fullURL.replace("https://", "http://");
            result = starWarsClient.getOne(URI.create(fullURL), Planet.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public Film getFilm(String fullURL) {
        Film result;
        try {
            result = starWarsClient.getOne(URI.create(fullURL), Film.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public ArrayList<String> getFilmTitles(ArrayList<String> filmUrls) {
        ArrayList<String> titles = new ArrayList<>();

        if (filmUrls == null) {
            return titles;
        }

        for (String filmUrl : filmUrls) {
            Film film = getFilm(filmUrl);
            titles.add(film.title());
        }

        return titles;
    }
}