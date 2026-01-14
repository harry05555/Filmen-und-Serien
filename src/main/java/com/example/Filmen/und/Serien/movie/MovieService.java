package com.example.Filmen.und.Serien.movie;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MovieService {

    private final MovieRepository repo;

    public List<Movie> getByTitleContaining(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }

    public MovieService(MovieRepository repo) {
        this.repo = repo;
    }

    public List<Movie> getAll() {
        return repo.findAll();
    }

    public Movie getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Movie save(Movie movie) {
        return repo.save(movie);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Movie> getByStatus(MovieStatus status) {
        return repo.findByStatus(status);
    }
}
