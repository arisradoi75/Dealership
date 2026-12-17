package com.exemple.companie.infrastructure.persistence.booking;

import com.exemple.companie.domain.booking.Booking;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

interface JpaBookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByRenterIdOrderByIdDesc(Integer renterId);

    boolean existsByCar_Id(Long carId);

    boolean existsByMotorcycle_Id(Long motorcycleId);

    @Query("select b from Booking b where b.status = com.exemple.companie.domain.booking.BookingStatus.ACTIVE and b.endDate < :date")
    List<Booking> findActiveEndedBefore(@Param("date") LocalDate date);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select b from Booking b where b.id = :id")
    Optional<Booking> findByIdForUpdate(@Param("id") Long id);
}
