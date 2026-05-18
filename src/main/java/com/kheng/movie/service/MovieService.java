package com.kheng.movie.service;

import com.kheng.movie.dto.MovieDTO;
import com.kheng.movie.entity.Movie;
import com.kheng.movie.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    public Movie addMovie(MovieDTO movieDTO) {
        Movie movie = new Movie();
        movie.setName(movieDTO.getName());
        movie.setDescription(movieDTO.getDescription());
        movie.setGenre(movieDTO.getGenre());
        movie.setDuration(movieDTO.getDuration());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setLanguage(movieDTO.getLanguage());
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public List<Movie> getMoviesByGenre(String genre) {
        Optional<List<Movie>> moviesByGenre = movieRepository.findMoviesByGenre(genre);
        if(moviesByGenre.isEmpty()) {
            throw new RuntimeException("No movies found for genre " + genre);
        }
        return moviesByGenre.get();
    }

    public List<Movie> getMoviesByLanguage(String language) {
        Optional<List<Movie>> moviesByLanguage = movieRepository.findMoviesByLanguage(language);
        if(moviesByLanguage.isEmpty()) {
            throw new RuntimeException("No movies found for language " + language);
        }
        return moviesByLanguage.get();
    }

    public Movie getMovieByTitle(String title) {
        Optional<Movie> movieByTitle = movieRepository.findMovieByName(title);
        if(movieByTitle.isEmpty()) {
            throw new RuntimeException("No movie found for title " + title);
        }
        return movieByTitle.get();
    }

    public Movie updateMovie(Long id, MovieDTO movieDTO) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("No movie found for id " + id)
                );

        movie.setName(movieDTO.getName());
        movie.setDescription(movieDTO.getDescription());
        movie.setGenre(movieDTO.getGenre());
        movie.setDuration(movieDTO.getDuration());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setLanguage(movieDTO.getLanguage());
        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("No movie found for id " + id)
                );
        movieRepository.delete(movie);
    }
}
