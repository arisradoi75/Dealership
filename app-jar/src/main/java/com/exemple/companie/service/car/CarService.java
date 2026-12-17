package com.exemple.companie.service.car;

import com.exemple.companie.domain.booking.BookingRepository;
import com.exemple.companie.domain.car.Car;
import com.exemple.companie.domain.car.CarRepository;
import com.exemple.companie.domain.exception.ConflictException;
import com.exemple.companie.domain.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Serviciul doar coordonează: cere repository-urilor datele și lasă domeniul să decidă.
@Service
public class CarService {

    private final CarRepository carRepository;
    private final BookingRepository bookingRepository;

    public CarService(CarRepository carRepository, BookingRepository bookingRepository) {
        this.carRepository = carRepository;
        this.bookingRepository = bookingRepository;
    }

    public Car addCar(Car car) {
        if (carRepository.existsByLicensePlate(car.getLicensePlate())) {
            throw new ConflictException("License plate is already used");
        }
        return carRepository.save(car);
    }

    @Transactional
    public void deleteCarById(Long id) {
        Car car = carRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new NotFoundException("Car not found"));
        // Păstrăm istoricul: o mașină cu rezervări nu se șterge.
        if (bookingRepository.existsByCarId(id)) {
            throw new ConflictException("Car has bookings and cannot be deleted");
        }
        carRepository.delete(car);
    }

    public List<Car> getCars() {
        return carRepository.findAll();
    }

    public List<Car> getCarFromBrand(String brand) {
        return carRepository.findByBrand(brand);
    }

    public List<Car> getCarByPriceAsc() {
        return carRepository.findAllOrderByDailyPriceAsc();
    }

    public List<Car> getCarByPriceDesc() {
        return carRepository.findAllOrderByDailyPriceDesc();
    }
}
