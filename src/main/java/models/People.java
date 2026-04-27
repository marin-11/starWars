package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.ArrayList;

@JsonIgnoreProperties(ignoreUnknown = true)
public record People(
        int count,
        String next,
        String previous,
        ArrayList<Person> results
) {
}