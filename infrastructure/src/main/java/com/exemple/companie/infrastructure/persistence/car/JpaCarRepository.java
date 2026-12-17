package com.exemple.companie.infrastructure.persistence.car;

import com.exemple.companie.domain.car.Car;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

// Partea "magică" Spring Data: din numele metodelor generează singur SQL-ul.
interface JpaCarRepository extends JpaRepository<Car, Long> {

    boolean existsByLicensePlate(String licensePlate);

    List<Car> findByBrand(String brand);

    List<Car> findAllByOrderByDailyPriceAsc();

    List<Car> findAllByOrderByDailyPriceDesc();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from Car c where c.id = :id")
    Optional<Car> findByIdForUpdate(@Param("id") Long id);
}
