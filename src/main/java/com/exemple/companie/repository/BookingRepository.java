package com.exemple.companie.repository;

import com.exemple.companie.model.Booking;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("select b from Booking b join fetch b.car where b.user.email = :email order by b.id desc")
    List<Booking> findAllByRenterEmail(@Param("email") String email);

    // Blocare la return, ca aceeași rezervare să nu fie returnată de două ori în paralel.
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select b from Booking b where b.id = :id")
    Optional<Booking> findByIdForUpdate(@Param("id") Long id);

    boolean existsByCarId(Long carId);
}
