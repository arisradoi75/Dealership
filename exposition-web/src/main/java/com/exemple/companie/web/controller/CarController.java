package com.exemple.companie.web.controller;

import com.exemple.companie.domain.car.Car;
import com.exemple.companie.service.CarService;
import com.exemple.companie.web.dto.AddCarRequest;
import com.exemple.companie.web.dto.CarResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/all")
    public List<CarResponse> getAllCars() {
        return toResponses(carService.getCars());
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/add")
    public CarResponse addCar(@Valid @RequestBody AddCarRequest request) {
        return CarResponse.from(carService.addCar(request.toCar()));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCarById(@PathVariable Long id) {
        carService.deleteCarById(id);
    }

    @GetMapping("/brand/{marca}")
    public List<CarResponse> getCarFromBrand(@PathVariable String marca) {
        return toResponses(carService.getCarFromBrand(marca));
    }

    @GetMapping("/priceAsc")
    public List<CarResponse> getCarByPriceAsc() {
        return toResponses(carService.getCarByPriceAsc());
    }

    @GetMapping("/priceDesc")
    public List<CarResponse> getCarByPriceDesc() {
        return toResponses(carService.getCarByPriceDesc());
    }

    private List<CarResponse> toResponses(List<Car> cars) {
        return cars.stream().map(CarResponse::from).toList();
    }
}
