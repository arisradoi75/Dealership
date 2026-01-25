package com.exemple.companie.controller;

import com.exemple.companie.dto.BookingDTO;
import com.exemple.companie.model.Booking;
import com.exemple.companie.repository.BookingRepository;
import com.exemple.companie.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/rent")
    public ResponseEntity<Booking> rentCar(@RequestBody BookingDTO bookingDTO , Principal principal) {
        String username = principal.getName();

        Booking booking = bookingService.createBooking(bookingDTO , username);
        return ResponseEntity.ok(booking);
    }

}
