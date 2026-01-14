package com.example.Filmen.und.Serien.util;

import com.example.Filmen.und.Serien.movie.Movie;
import com.example.Filmen.und.Serien.movie.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final MovieRepository repo;
    private final ObjectMapper mapper = new ObjectMapper();

    public DataLoader(MovieRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) throws Exception {

        if (repo.count() > 0) return;

        InputStream is = getClass().getResourceAsStream("/movies-starter-data.json");

        List<Movie> movies = Arrays.asList(mapper.readValue(is, Movie[].class));

        repo.saveAll(movies);

        System.out.println("Imported " + movies.size() + " movies");
    }
}