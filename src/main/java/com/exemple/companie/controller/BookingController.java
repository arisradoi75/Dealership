package com.exemple.companie.controller;

import com.exemple.companie.dto.BookingDTO;
import com.exemple.companie.dto.BookingResponse;
import com.exemple.companie.dto.MyBookingResponse;
import com.exemple.companie.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/rent")
    public BookingResponse rentCar(@Valid @RequestBody BookingDTO bookingDTO, Principal principal) {
        return bookingService.createBooking(bookingDTO, principal.getName());
    }

    @PostMapping("/{id}/return")
    public BookingResponse returnCar(@PathVariable Long id, Principal principal) {
        return bookingService.returnCar(id, principal.getName());
    }

    @GetMapping("/my")
    public List<MyBookingResponse> getMyBookings(Principal principal) {
        return bookingService.getBookings(principal.getName());
    }
}
