package com.exemple.companie.service;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingRepository;
import com.exemple.companie.domain.booking.CarRentalService;
import com.exemple.companie.domain.booking.RentalPeriod;
import com.exemple.companie.domain.car.Car;
import com.exemple.companie.domain.car.CarRepository;
import com.exemple.companie.domain.exception.NotFoundException;
import com.exemple.companie.domain.user.User;
import com.exemple.companie.domain.user.UserRepository;
import com.exemple.companie.event.BookingCreatedEvent;
import com.exemple.companie.event.BookingReturnedEvent;
import com.exemple.companie.event.DomainEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Înainte, aici stătea toată logica (preț, status, "rented"). Acum rămân doar pașii:
// 1. încarcă ce trebuie  2. lasă domeniul să decidă  3. salvează  4. anunță ce s-a întâmplat.
@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CarRepository carRepository;
    private final UserRepository userRepository;
    private final CarRentalService carRentalService;
    private final DomainEventPublisher events;

    public BookingService(BookingRepository bookingRepository, CarRepository carRepository,
                          UserRepository userRepository, CarRentalService carRentalService,
                          DomainEventPublisher events) {
        this.bookingRepository = bookingRepository;
        this.carRepository = carRepository;
        this.userRepository = userRepository;
        this.carRentalService = carRentalService;
        this.events = events;
    }

    @Transactional
    public Booking createBooking(Long carId, LocalDate startDate, LocalDate endDate, String email) {
        RentalPeriod period = new RentalPeriod(startDate, endDate);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));
        Car car = carRepository.findByIdForUpdate(carId)
                .orElseThrow(() -> new NotFoundException("Car not found"));

        // Domeniul decide (mașina liberă? cât costă?). Mașina modificată se salvează singură la finalul tranzacției.
        Booking booking = bookingRepository.save(carRentalService.rent(user.getId(), car, period));

        events.publish(new BookingCreatedEvent(booking.getId(), booking.getRenterId(),
                booking.getCarId(), booking.getTotalPrice()));
        return booking;
    }

    @Transactional
    public Booking returnCar(Long bookingId, String email) {
        // O rezervare a altcuiva este tratată ca inexistentă.
        Integer userId = userRepository.findByEmail(email)
                .map(User::getId)
                .orElseThrow(() -> new NotFoundException("Booking not found"));
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .filter(found -> found.isOwnedBy(userId))
                .orElseThrow(() -> new NotFoundException("Booking not found"));
        Car car = carRepository.findByIdForUpdate(booking.getCarId())
                .orElseThrow(() -> new NotFoundException("Car not found"));

        carRentalService.giveBack(booking, car);

        events.publish(new BookingReturnedEvent(booking.getId(), booking.getRenterId(), booking.getCarId()));
        return booking;
    }

    @Transactional(readOnly = true)
    public List<BookingWithCar> getBookings(String email) {
        return userRepository.findByEmail(email)
                .map(User::getId)
                .map(this::bookingsWithCars)
                .orElse(List.of());
    }

    private List<BookingWithCar> bookingsWithCars(Integer userId) {
        List<Booking> bookings = bookingRepository.findAllByRenterId(userId);
        List<Long> carIds = bookings.stream().map(Booking::getCarId).distinct().toList();
        Map<Long, Car> carsById = carRepository.findAllById(carIds).stream()
                .collect(Collectors.toMap(Car::getId, Function.identity()));
        return bookings.stream()
                .map(booking -> new BookingWithCar(booking, carsById.get(booking.getCarId())))
                .toList();
    }
}
