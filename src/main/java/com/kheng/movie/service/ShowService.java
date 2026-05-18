package com.kheng.movie.service;

import com.kheng.movie.dto.ShowDTO;
import com.kheng.movie.entity.Booking;
import com.kheng.movie.entity.Movie;
import com.kheng.movie.entity.Show;
import com.kheng.movie.entity.Theater;
import com.kheng.movie.repository.MovieRepository;
import com.kheng.movie.repository.ShowRepository;
import com.kheng.movie.repository.TheaterRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ShowService {
    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheaterRepository theaterRepository;

    @Transactional
    public Show createShow(ShowDTO showDTO) {
        Movie movie = movieRepository.findById(showDTO.getMovieId())
                .orElseThrow(
                        ()-> new RuntimeException("Movie Not Found")
                );

        Theater theater = theaterRepository.findById(showDTO.getTheaterId())
                .orElseThrow(
                        ()-> new RuntimeException("Theater Not Found")
                );

        Show show = new Show();
        show.setShowTime(showDTO.getShowTime());
        show.setPrice(showDTO.getPrice());
        show.setMovie(movie);
        show.setTheater(theater);

        return showRepository.save(show);
    }

    public List<Show> getAllShow() {
        return showRepository.findAll();
    }

    public List<Show> getShowByMovie(Long id) {
        Optional<List<Show>> shows = showRepository.findByMovieId(id);
        if(shows.isEmpty()) {
            throw new RuntimeException("Show Not Found");
        }
        return shows.get();
    }

    public List<Show> getShowByTheater(Long id) {
        Optional<List<Show>> shows = showRepository.findByTheaterId(id);
        if(shows.isEmpty()) {
            throw new RuntimeException("Show Not Found");
        }
        return shows.get();
    }

    @Transactional
    public Show updateShow(Long id, ShowDTO showDTO) {
        Show show = showRepository.findById(id)
                .orElseThrow(
                        ()-> new RuntimeException("Show Not Found")
                );
        Movie movie = movieRepository.findById(showDTO.getMovieId())
                .orElseThrow(
                        ()-> new RuntimeException("Movie Not Found")
                );

        Theater theater = theaterRepository.findById(showDTO.getTheaterId())
                .orElseThrow(
                        ()-> new RuntimeException("Theater Not Found")
                );

        show.setShowTime(showDTO.getShowTime());
        show.setPrice(showDTO.getPrice());
        show.setMovie(movie);
        show.setTheater(theater);

        return showRepository.save(show);
    }

    @Transactional
    public void deleteShow(Long id) {
        Show show = showRepository.findById(id)
                .orElseThrow(
                        ()-> new RuntimeException("Show Not Found")
                );

        List<Booking> bookings = show.getBookings();
        if(!bookings.isEmpty()) {
            throw new RuntimeException("Cannot delete show with existing bookings");
        }

        showRepository.deleteById(show.getId());
    }
}
