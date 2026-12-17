package com.exemple.companie.infrastructure.persistence.motorcycle;

import com.exemple.companie.domain.motorcycle.Motorcycle;
import com.exemple.companie.domain.motorcycle.MotorcycleRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface JpaMotorcycleRepository extends JpaRepository<Motorcycle, Long>, MotorcycleRepository {

    @Override
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select m from Motorcycle m where m.id = :id")
    Optional<Motorcycle> findByIdForUpdate(@Param("id") Long id);
}
