package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Film(String title,
                   String episode_id,

                   @JsonProperty("opening_crawl")
                   String openingCrawl,

                   String director,
                   String producer,

                   @JsonProperty("release_date")
                   String releaseDate,

                   ArrayList<String> characters,
                   ArrayList<String> planets,
                   ArrayList<String> vehicles,
                   ArrayList<String> species,
                   ArrayList<String> starships,
                   String created,
                   String edited,
                   String url


) {
}