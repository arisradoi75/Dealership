package com.exemple.companie.service;

import com.exemple.companie.auth.entities.User;
import com.exemple.companie.auth.repositories.UserRepository;
import com.exemple.companie.auth.utils.RegisterRequest;
import com.exemple.companie.dto.BookingDTO;
import com.exemple.companie.model.Booking;
import com.exemple.companie.model.Car;
import com.exemple.companie.model.CarType;
import com.exemple.companie.repository.BookingRepository;
import com.exemple.companie.repository.CarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CarRepository carRepository;

    private final UserRepository userRepository;
    public BookingService(BookingRepository bookingRepository, CarRepository carRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.carRepository = carRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Booking createBooking(BookingDTO bookingDTO , String email){
        User user = userRepository.findByEmail(email).get();

        Car car = carRepository.findById(bookingDTO.getCarId()).get();
        if(car.isRented()){
            throw new IllegalStateException("Car is already rented");
        }
        long zile = ChronoUnit.DAYS.between(bookingDTO.getStartDate(), bookingDTO.getEndDate());

        double pretZi = car.getPret();
        double pretTotal = pretZi * zile;

        if(car.getCarType() == CarType.ELECTRIC){
            pretTotal = pretTotal * 0.9;
        } else if(car.getCarType() == CarType.FUEL){
            pretTotal = pretTotal * 1.5;
        }
        Booking booking = Booking.builder()
                .user(user)
                .car(car)
                .startDate(bookingDTO.getStartDate())
                .endDate(bookingDTO.getEndDate())
                .totalPrice(pretTotal)
                .status("ACTIVE")
                .build();

        car.setRented(true);
        carRepository.save(car);

        return bookingRepository.save(booking);
    }



}
