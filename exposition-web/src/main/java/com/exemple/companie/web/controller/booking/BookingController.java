package com.exemple.companie.web.controller.booking;

import com.exemple.companie.service.booking.BookingService;
import com.exemple.companie.web.dto.booking.BookingDTO;
import com.exemple.companie.web.dto.booking.BookingResponse;
import com.exemple.companie.web.dto.booking.MyBookingResponse;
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
    public BookingResponse rentCar(@Valid @RequestBody BookingDTO request, Principal principal) {
        return BookingResponse.from(bookingService.createBooking(
                request.getCarId(), request.getStartDate(), request.getEndDate(), principal.getName()));
    }

    @PostMapping("/rent-motorcycle")
    public BookingResponse rentMotorcycle(@Valid @RequestBody BookingDTO request, Principal principal) {
        return BookingResponse.from(bookingService.createBookingForMotorcycle(
                request.getMotorcycleId(), request.getStartDate(), request.getEndDate(), principal.getName()));
    }

    @PostMapping("/{id}/return")
    public BookingResponse returnCar(@PathVariable Long id, Principal principal) {
        return BookingResponse.from(bookingService.returnBooking(id, principal.getName()));
    }

    @GetMapping("/my")
    public List<MyBookingResponse> getMyBookings(Principal principal) {
        return bookingService.getBookings(principal.getName()).stream()
                .map(MyBookingResponse::from)
                .toList();
    }
}
