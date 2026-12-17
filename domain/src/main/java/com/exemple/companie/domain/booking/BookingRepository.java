package com.exemple.companie.domain.booking;

import com.exemple.companie.domain.DDD;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@DDD.Repository
public interface BookingRepository {

    Booking save(Booking booking);

    // Blocare la return, ca aceeași rezervare să nu fie returnată de două ori în paralel.
    Optional<Booking> findByIdForUpdate(Long id);

    // Cele mai noi primele.
    List<Booking> findAllByRenterId(Integer renterId);

    boolean existsByCarId(Long carId);

    boolean existsByMotorcycleId(Long motorcycleId);

    // Rezervări încă active al căror termen a trecut (le folosește jobul de noapte).
    List<Booking> findActiveEndedBefore(LocalDate date);
}
