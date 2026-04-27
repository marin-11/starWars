package backend.services;

import backend.Helpers;
import backend.HttpClient;
import models.People;
import models.Person;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class PeopleService {
    HttpClient starWarsClient;
    String baseUrl;
    ArrayList<Person> results = new ArrayList<>();

    public PeopleService(HttpClient starWarsClient, String baseUrl) {
        this.starWarsClient = starWarsClient;
        this.baseUrl = Helpers.normalizeBaseURL(baseUrl);
    }

    public ArrayList<Person> getPeople() {
        if (results.size() != 0) return results;

        Person[] result;
        String nextURL = "";
        try {
            result = starWarsClient.getOne(baseUrl, Person[].class);
//            while (true) {
//                result = starWarsClient.getOne(baseUrl + nextURL, Person.class);
//                results.addAll(result.results());
//                if (result.next() == null) break;
//                nextURL = result.next().substring(result.next().indexOf("?"));
//            }
//            return result;
            return new ArrayList<>(Arrays.asList(result));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
