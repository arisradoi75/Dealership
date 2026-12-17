package com.exemple.companie.infrastructure.persistence.booking;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
class BookingRepositoryAdapter implements BookingRepository {

    private final JpaBookingRepository jpa;

    BookingRepositoryAdapter(JpaBookingRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Booking save(Booking booking) {
        return jpa.save(booking);
    }

    @Override
    public Optional<Booking> findByIdForUpdate(Long id) {
        return jpa.findByIdForUpdate(id);
    }

    @Override
    public List<Booking> findAllByRenterId(Integer renterId) {
        return jpa.findByRenterIdOrderByIdDesc(renterId);
    }

    @Override
    public boolean existsByCarId(Long carId) {
        return jpa.existsByCar_Id(carId);
    }

    @Override
    public boolean existsByMotorcycleId(Long motorcycleId) {
        return jpa.existsByMotorcycle_Id(motorcycleId);
    }

    @Override
    public List<Booking> findActiveEndedBefore(LocalDate date) {
        return jpa.findActiveEndedBefore(date);
    }
}
