package com.exemple.companie.web.controller.car;

import com.exemple.companie.service.car.CarService;
import com.exemple.companie.web.dto.car.AddCarRequest;
import com.exemple.companie.web.dto.car.CarResponse;
import com.exemple.companie.web.mapper.car.CarMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    private final CarMapper carMapper;

    public CarController(CarService carService, CarMapper carMapper) {
        this.carService = carService;
        this.carMapper = carMapper;
    }

    @GetMapping("/all")
    public List<CarResponse> getAllCars() {
        return carMapper.toDto(carService.getCars());
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/add")
    public CarResponse addCar(@Valid @RequestBody AddCarRequest request) {
        return carMapper.toDto(carService.addCar(carMapper.fromDto(request)));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCarById(@PathVariable Long id) {
        carService.deleteCarById(id);
    }

    @GetMapping("/brand/{marca}")
    public List<CarResponse> getCarFromBrand(@PathVariable String marca) {
        return carMapper.toDto(carService.getCarFromBrand(marca));
    }

    @GetMapping("/priceAsc")
    public List<CarResponse> getCarByPriceAsc() {
        return carMapper.toDto(carService.getCarByPriceAsc());
    }

    @GetMapping("/priceDesc")
    public List<CarResponse> getCarByPriceDesc() {
        return carMapper.toDto(carService.getCarByPriceDesc());
    }
}
