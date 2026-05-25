package com.kheng.movie.service;

import com.kheng.movie.dto.BookingDTO;
import com.kheng.movie.entity.Booking;
import com.kheng.movie.entity.BookingStatus;
import com.kheng.movie.entity.Show;
import com.kheng.movie.entity.User;
import com.kheng.movie.repository.BookingRepository;
import com.kheng.movie.repository.ShowRepository;
import com.kheng.movie.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;
    private final UserRepository userRepository;

    public Booking createBooking(BookingDTO bookingDTO) {
        Show show = showRepository.findById(bookingDTO.getShowId())
                .orElseThrow(
                        () -> new RuntimeException("Show Not Found")
                );

        if (!isSeatAvailable(bookingDTO.getShowId(), bookingDTO.getNumberOfSeats())) {
            throw new RuntimeException("Not enough seats available");
        }

        if (bookingDTO.getSeatNumbers().size() != bookingDTO.getNumberOfSeats()) {
            throw new RuntimeException("Number of seats not equal to number of seats");
        }

        validateDuplicateSeats(bookingDTO.getShowId(), bookingDTO.getSeatNumbers());

        User user = userRepository.findById(bookingDTO.getUserId())
                .orElseThrow(
                        () -> new RuntimeException("User Not Found")
                );

        Booking booking = new Booking();
        booking.setShow(show);
        booking.setUser(user);
        booking.setSeatNumbers(bookingDTO.getSeatNumbers());
        booking.setNumberOfSeats(bookingDTO.getNumberOfSeats());
        booking.setPrice(calculateTotalAmount(show.getPrice(), bookingDTO.getNumberOfSeats()));
        booking.setBookingTime(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.PENDING);
        return bookingRepository.save(booking);
    }

    private Double calculateTotalAmount(Double price, Integer numberOfSeats) {
        return price * numberOfSeats;
    }

    private boolean isSeatAvailable(Long showId, Integer numberOfSeats) {
        Show show = showRepository.findById(showId)
                .orElseThrow(
                        () -> new RuntimeException("Show Not Found")
                );

        int bookedSeats = show.getBookings().stream()
                .filter(booking -> booking.getBookingStatus() != BookingStatus.CANCELLED)
                .mapToInt(Booking::getNumberOfSeats)
                .sum();

        return show.getTheater().getTheaterCapacity() - bookedSeats >= numberOfSeats;
    }

    private void validateDuplicateSeats(Long showId, List<String> seatNumbers) {
        Show show = showRepository.findById(showId).orElseThrow(
                () -> new RuntimeException("Show Not Found"));

        Set<String> occupiedSeats = show.getBookings().stream()
                .filter(b -> b.getBookingStatus() != BookingStatus.CANCELLED)
                .flatMap(b -> b.getSeatNumbers().stream())
                .collect(Collectors.toSet());

        List<String> duplicateSeats = seatNumbers.stream()
                .map(String::valueOf)
                .filter(occupiedSeats::contains)
                .toList();

        if (!duplicateSeats.isEmpty()) {
            throw new RuntimeException("Seats already booked: " + duplicateSeats);
        }
    }

    public List<Booking> getUserBooking(Long id) {
        return bookingRepository.findByUserId(id);
    }

    public List<Booking> getShowBooking(Long id) {
        return bookingRepository.findByShowId(id);
    }

    public Booking confirmBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Booking Not Found")
                );
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Booking Not Found")
                );
        validateCancellation(booking);
        booking.setBookingStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }

    private void validateCancellation(Booking booking) {
        LocalDateTime showTime =  booking.getShow().getShowTime();
        LocalDateTime deadline = showTime.minusHours(2);

        if(LocalDateTime.now().isAfter(deadline)) {
            throw new RuntimeException("Cannot cancel Booking");
        }

        if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking already cancelled");
        }
    }

    public List<Booking> getBookingByStatus(BookingStatus status) {
        return bookingRepository.findByBookingStatus(status);
    }
}
