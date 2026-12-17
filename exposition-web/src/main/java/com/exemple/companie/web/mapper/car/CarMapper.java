package com.exemple.companie.web.mapper.car;

import com.exemple.companie.domain.car.Car;
import com.exemple.companie.web.dto.car.AddCarRequest;
import com.exemple.companie.web.dto.car.CarResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CarMapper {

    // Implementarea o generează MapStruct la compilare.
    CarResponse toDto(Car car);

    List<CarResponse> toDto(List<Car> cars);

    // Scrisă de mână: Car nu are setteri și se creează doar prin register(), care verifică regulile.
    default Car fromDto(AddCarRequest request) {
        return Car.register(request.licensePlate(), request.brand(), request.model(), request.color(),
                request.manufactureYear(), request.fuelType(), request.horsepower(), request.dailyPrice(), request.carType());
    }
}
