package com.kheng.movie.controller;

import com.kheng.movie.dto.BookingDTO;
import com.kheng.movie.entity.Booking;
import com.kheng.movie.entity.BookingStatus;
import com.kheng.movie.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping("/createbooking")
    public ResponseEntity<Booking> createBooking(@RequestBody BookingDTO bookingDTO){
        return ResponseEntity.ok(bookingService.createBooking(bookingDTO));
    }

    @GetMapping("/getuserbooking/{id}")
    public ResponseEntity<List<Booking>> getUserBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getUserBooking(id));
    }

    @GetMapping("/getshowbooking/{id}")
    public ResponseEntity<List<Booking>> getShowBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getShowBooking(id));
    }

    @PutMapping("{id}/confirm")
    public ResponseEntity<Booking> confirmBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.confirmBooking(id));
    }

    @PutMapping("{id}/cancel")
    public ResponseEntity<Booking> cancelBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }

    @GetMapping("/getbookingbystatus/{status}")
    public ResponseEntity<List<Booking>> getBookingByStatus(@PathVariable BookingStatus status){
        return ResponseEntity.ok(bookingService.getBookingByStatus(status));
    }
}
