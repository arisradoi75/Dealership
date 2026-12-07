package com.exemple.companie.service;

import com.exemple.companie.auth.entities.User;
import com.exemple.companie.auth.repositories.UserRepository;
import com.exemple.companie.dto.BookingDTO;
import com.exemple.companie.dto.BookingResponse;
import com.exemple.companie.dto.MyBookingResponse;
import com.exemple.companie.exception.ApiException;
import com.exemple.companie.model.Booking;
import com.exemple.companie.model.BookingStatus;
import com.exemple.companie.model.Car;
import com.exemple.companie.model.CarType;
import com.exemple.companie.repository.BookingRepository;
import com.exemple.companie.repository.CarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingService {

    private static final double ELECTRIC_FACTOR = 0.9;
    private static final double FUEL_FACTOR = 1.5;

    private final BookingRepository bookingRepository;
    private final CarRepository carRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, CarRepository carRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.carRepository = carRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public BookingResponse createBooking(BookingDTO bookingDTO, String email) {
        if (!bookingDTO.getEndDate().isAfter(bookingDTO.getStartDate())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "End date must be after start date");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        Car car = carRepository.findByIdForUpdate(bookingDTO.getCarId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Car not found"));
        if (car.isRented()) {
            throw new ApiException(HttpStatus.CONFLICT, "Car is already rented");
        }

        Booking booking = Booking.builder()
                .user(user)
                .car(car)
                .startDate(bookingDTO.getStartDate())
                .endDate(bookingDTO.getEndDate())
                .totalPrice(totalPrice(car, bookingDTO))
                .status(BookingStatus.ACTIVE)
                .build();

        car.setRented(true);

        return BookingResponse.from(bookingRepository.save(booking));
    }

    @Transactional
    public BookingResponse returnCar(Long bookingId, String email) {
        // O rezervare a altcuiva este tratată ca inexistentă.
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .filter(found -> found.getUser().getEmail().equals(email))
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Booking not found"));
        if (booking.getStatus() != BookingStatus.ACTIVE) {
            throw new ApiException(HttpStatus.CONFLICT, "Booking is not active");
        }

        booking.setStatus(BookingStatus.COMPLETED);
        booking.getCar().setRented(false);

        return BookingResponse.from(booking);
    }

    @Transactional(readOnly = true)
    public List<MyBookingResponse> getBookings(String email) {
        return bookingRepository.findAllByRenterEmail(email).stream()
                .map(MyBookingResponse::from)
                .toList();
    }

    private double totalPrice(Car car, BookingDTO bookingDTO) {
        long zile = ChronoUnit.DAYS.between(bookingDTO.getStartDate(), bookingDTO.getEndDate());
        double factor = car.getCarType() == CarType.ELECTRIC ? ELECTRIC_FACTOR : FUEL_FACTOR;
        return Math.round(car.getPret() * zile * factor * 100) / 100.0;
    }
}
