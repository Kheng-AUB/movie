package com.kheng.movie.repository;

import com.kheng.movie.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

public interface TheaterRepository extends JpaRepository<Theater, Long> {
    Optional<List<Theater>> findByTheaterLocation(@RequestParam String location);
}
