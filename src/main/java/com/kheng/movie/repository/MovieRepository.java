package com.kheng.movie.repository;

import com.kheng.movie.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie,Long> {
    Optional<List<Movie>> findMoviesByGenre(@RequestParam String genre);
    Optional<List<Movie>> findMoviesByLanguage(@RequestParam String language);
    Optional<Movie> findMovieByName(@RequestParam String title);
}
