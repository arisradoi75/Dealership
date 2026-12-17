package com.exemple.companie.service.booking;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingRepository;
import com.exemple.companie.domain.booking.RentalPeriod;
import com.exemple.companie.domain.car.Car;
import com.exemple.companie.domain.car.CarRepository;
import com.exemple.companie.domain.exception.BusinessRuleViolationException;
import com.exemple.companie.domain.exception.NotFoundException;
import com.exemple.companie.domain.motorcycle.Motorcycle;
import com.exemple.companie.domain.motorcycle.MotorcycleRepository;
import com.exemple.companie.domain.user.User;
import com.exemple.companie.domain.user.UserRepository;
import com.exemple.companie.event.booking.BookingCreatedEvent;
import com.exemple.companie.event.booking.BookingReturnedEvent;
import com.exemple.companie.event.DomainEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

// Înainte, aici stătea toată logica (preț, status, "rented"). Acum rămân doar pașii:
// 1. încarcă ce trebuie  2. lasă domeniul să decidă  3. salvează  4. anunță ce s-a întâmplat.
@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CarRepository carRepository;
    private final MotorcycleRepository motorcycleRepository;
    private final UserRepository userRepository;
    private final DomainEventPublisher events;

    public BookingService(BookingRepository bookingRepository, CarRepository carRepository,
                          MotorcycleRepository motorcycleRepository, UserRepository userRepository,
                          DomainEventPublisher events) {
        this.bookingRepository = bookingRepository;
        this.carRepository = carRepository;
        this.motorcycleRepository = motorcycleRepository;
        this.userRepository = userRepository;
        this.events = events;
    }

    @Transactional
    public Booking createBooking(Long carId, LocalDate startDate, LocalDate endDate, String email) {
        requireId(carId, "carId");
        RentalPeriod period = new RentalPeriod(startDate, endDate);
        Integer userId = findUserId(email);
        Car car = carRepository.findByIdForUpdate(carId)
                .orElseThrow(() -> new NotFoundException("Car not found"));

        // Domeniul decide (mașina liberă? cât costă?). Mașina modificată se salvează singură la finalul tranzacției.
        return saveAndPublish(Booking.open(userId, car, period));
    }

    @Transactional
    public Booking createBookingForMotorcycle(Long motorcycleId, LocalDate startDate, LocalDate endDate, String email) {
        requireId(motorcycleId, "motorcycleId");
        RentalPeriod period = new RentalPeriod(startDate, endDate);
        Integer userId = findUserId(email);
        Motorcycle motorcycle = motorcycleRepository.findByIdForUpdate(motorcycleId)
                .orElseThrow(() -> new NotFoundException("Motorcycle not found"));

        return saveAndPublish(Booking.open(userId, motorcycle, period));
    }

    @Transactional
    public Booking returnBooking(Long bookingId, String email) {
        // O rezervare a altcuiva este tratată ca inexistentă.
        Integer userId = userRepository.findByEmail(email)
                .map(User::getId)
                .orElseThrow(() -> new NotFoundException("Booking not found"));
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .filter(found -> found.isOwnedBy(userId))
                .orElseThrow(() -> new NotFoundException("Booking not found"));
        lockVehicle(booking);

        booking.complete();

        events.publish(new BookingReturnedEvent(booking.getId(), booking.getRenterId(),
                booking.getCarId(), booking.getMotorcycleId()));
        return booking;
    }

    private void requireId(Long id, String field) {
        if (id == null) {
            throw new BusinessRuleViolationException(field + " is required");
        }
    }

    private Integer findUserId(String email) {
        return userRepository.findByEmail(email)
                .map(User::getId)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    private Booking saveAndPublish(Booking newBooking) {
        Booking booking = bookingRepository.save(newBooking);
        events.publish(new BookingCreatedEvent(booking.getId(), booking.getRenterId(),
                booking.getCarId(), booking.getMotorcycleId(), booking.getTotalPrice()));
        return booking;
    }

    // Blocăm rândul vehiculului înainte să-l eliberăm.
    private void lockVehicle(Booking booking) {
        if (booking.getCarId() != null) {
            carRepository.findByIdForUpdate(booking.getCarId())
                    .orElseThrow(() -> new NotFoundException("Car not found"));
        } else {
            motorcycleRepository.findByIdForUpdate(booking.getMotorcycleId())
                    .orElseThrow(() -> new NotFoundException("Motorcycle not found"));
        }
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookings(String email) {
        return userRepository.findByEmail(email)
                .map(user -> bookingRepository.findAllByRenterId(user.getId()))
                .orElse(List.of());
    }
}
