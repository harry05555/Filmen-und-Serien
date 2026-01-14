package com.example.Filmen.und.Serien.movie;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

import static com.example.Filmen.und.Serien.movie.MovieStatus.WATCHING;
import static com.example.Filmen.und.Serien.movie.MovieStatus.WATCHLIST;

@Controller
@RequestMapping("/")
public class MovieHtmlController {

    private final MovieService service;

    public MovieHtmlController(MovieService service) {
        this.service = service;
    }

    @GetMapping("/search")
    public String listAll(@RequestParam(value = "search", required = false) String search, Model model) {
        List<Movie> movies;

        if (search != null && !search.isEmpty()) {
            movies = service.getByTitleContaining(search); // Service-Methode
        } else {
            movies = service.getAll();
        }

        model.addAttribute("movies", movies);
        model.addAttribute("search", search); // damit th:value funktioniert

        return "movies/index";
    }

    @GetMapping
    public String listAll(Model model) {
        model.addAttribute("movies", service.getAll());
        return "movies/index";   // templates/movies/index.html
    }

    @GetMapping("/{id}/status")
    public String statusPage(@PathVariable Long id, Model model) {
        model.addAttribute("movie", service.getById(id));
        return "movies/status-wechseln";
    }

    @PostMapping("/{id}/update-status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam MovieStatus status) {

        Movie movie = service.getById(id);
        movie.setStatus(status);
        service.save(movie);

        return "redirect:/";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("movie", service.getById(id));
        return "movies/details"; // templates/movies/details.html
    }

    @GetMapping("/status/{status}")
    public String listByStatus(@PathVariable MovieStatus status, Model model) {
        model.addAttribute("movies", service.getByStatus(status));
        model.addAttribute("status", status);
        return "movies/index";
    }

    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("movies", service.getAll());
        model.addAttribute("newMovie", new Movie());
        return "movies/admin"; // templates/movies/admin.html
    }

    @PostMapping("/admin/add")
    public String addMovie(@ModelAttribute Movie movie) {
        service.save(movie);
        return "redirect:/admin";
    }

    @PostMapping("/admin/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin";
    }

    @PostMapping("/{id}/next-status")
    public String I(@PathVariable Long id) {
        Movie m = service.getById(id);

        switch (m.getStatus()) {
            case WATCHLIST -> m.setStatus(WATCHING);
            case WATCHING -> m.setStatus(MovieStatus.FINISHED);
            case FINISHED -> m.setStatus(WATCHLIST); // optional
        }

        service.save(m);
        return "redirect:/movies";
    }

    @GetMapping("/admin/edit/{id}")
    public String editMovie(@PathVariable Long id, Model model) {
        Movie movie = service.getById(id);
        model.addAttribute("movie", movie);
        return "movies/admin-bearbeiten";
    }

    @PostMapping("/admin/update/{id}")
    public String updateMovie(@PathVariable Long id, @ModelAttribute Movie movie) {
        movie.setId(id); // sicherstellen, dass ID gesetzt bleibt
        service.save(movie);
        return "redirect:/admin";
    }
}