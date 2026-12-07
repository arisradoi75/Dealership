package com.exemple.companie.service;

import com.exemple.companie.dto.AddCarRequest;
import com.exemple.companie.dto.CarResponse;
import com.exemple.companie.exception.ApiException;
import com.exemple.companie.model.Car;
import com.exemple.companie.repository.BookingRepository;
import com.exemple.companie.repository.CarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;
    private final BookingRepository bookingRepository;

    public CarService(CarRepository carRepository, BookingRepository bookingRepository) {
        this.carRepository = carRepository;
        this.bookingRepository = bookingRepository;
    }

    public CarResponse addCar(AddCarRequest request) {
        if (carRepository.existsByNrInmatriculare(request.licensePlate())) {
            throw new ApiException(HttpStatus.CONFLICT, "License plate is already used");
        }
        return CarResponse.from(carRepository.save(request.toCar()));
    }

    @Transactional
    public void deleteCarById(Long id) {
        Car car = carRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Car not found"));
        // Păstrăm istoricul: o mașină cu rezervări nu se șterge.
        if (bookingRepository.existsByCarId(id)) {
            throw new ApiException(HttpStatus.CONFLICT, "Car has bookings and cannot be deleted");
        }
        carRepository.delete(car);
    }

    public List<CarResponse> getCars() {
        return toResponses(carRepository.findAll());
    }

    public List<CarResponse> getCarFromBrand(String marca) {
        return toResponses(carRepository.findAll().stream()
                .filter(car -> marca.equals(car.getMarca()))
                .toList());
    }

    public List<CarResponse> getCarByPriceAsc() {
        return toResponses(carRepository.findAll().stream()
                .sorted(Comparator.comparingDouble(Car::getPret))
                .toList());
    }

    public List<CarResponse> getCarByPriceDesc() {
        return toResponses(carRepository.findAll().stream()
                .sorted(Comparator.comparingDouble(Car::getPret).reversed())
                .toList());
    }

    private List<CarResponse> toResponses(List<Car> cars) {
        return cars.stream().map(CarResponse::from).toList();
    }
}
