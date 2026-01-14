package com.example.Filmen.und.Serien.movie;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Enumerated(EnumType.STRING)
    private MovieType type;

    private String genre;

    private Integer releaseYear;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String posterUrl;

    private Double rating;

    @Enumerated(EnumType.STRING)
    private MovieStatus status;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
