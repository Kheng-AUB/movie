package com.kheng.movie.controller;

import com.kheng.movie.dto.ShowDTO;
import com.kheng.movie.entity.Show;
import com.kheng.movie.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/show")
@RequiredArgsConstructor
public class ShowController {
    private final ShowService showService;

    @PostMapping("/createshow")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Show> createShow(@RequestBody ShowDTO showDTO){
        return ResponseEntity.ok(showService.createShow(showDTO));
    }

    @GetMapping("/getallshow")
    public ResponseEntity<List<Show>> getAllShow(){
        return ResponseEntity.ok(showService.getAllShow());
    }

    @GetMapping("/getshowbymovie/{id}")
    public ResponseEntity<List<Show>> getShowByMovie(@PathVariable Long id){
        return ResponseEntity.ok(showService.getShowByMovie(id));
    }

    @GetMapping("/getshowbytheater/{id}")
    public ResponseEntity<List<Show>> getShowByTheater(@PathVariable Long id){
        return ResponseEntity.ok(showService.getShowByTheater(id));
    }

    @PutMapping("/updateshow/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Show> updateShow(@PathVariable Long id, @RequestBody ShowDTO showDTO){
        return ResponseEntity.ok(showService.updateShow(id, showDTO));
    }

    @DeleteMapping("/deleteshow/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id){
        showService.deleteShow(id);
        return ResponseEntity.ok().build();
    }
}
