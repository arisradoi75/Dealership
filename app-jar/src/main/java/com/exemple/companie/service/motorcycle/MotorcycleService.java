package com.exemple.companie.service.motorcycle;

import com.exemple.companie.domain.booking.BookingRepository;
import com.exemple.companie.domain.exception.ConflictException;
import com.exemple.companie.domain.exception.NotFoundException;
import com.exemple.companie.domain.motorcycle.Motorcycle;
import com.exemple.companie.domain.motorcycle.MotorcycleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MotorcycleService {

    private final MotorcycleRepository motorcycleRepository;

    private final BookingRepository bookingRepository;

    public MotorcycleService(MotorcycleRepository motorcycleRepository, BookingRepository bookingRepository) {
        this.motorcycleRepository = motorcycleRepository;
        this.bookingRepository = bookingRepository;
    }

    public Motorcycle addMotorcycle(Motorcycle motorcycle) {
        if (motorcycleRepository.existsByLicensePlate(motorcycle.getLicensePlate())) {
            throw new ConflictException("License plate is already used");
        }
        return motorcycleRepository.save(motorcycle);
    }

    @Transactional
    public void deleteMotorcycleById(Long id) {
        Motorcycle motorcycle = motorcycleRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new NotFoundException("Motorcycle not found"));
        // Păstrăm istoricul: o motocicletă cu rezervări nu se șterge.
        if (bookingRepository.existsByMotorcycleId(id)) {
            throw new ConflictException("Motorcycle has bookings and cannot be deleted");
        }
        motorcycleRepository.delete(motorcycle);
    }

    public List<Motorcycle> getMotorcycles() {
        return motorcycleRepository.findAll();
    }
}
