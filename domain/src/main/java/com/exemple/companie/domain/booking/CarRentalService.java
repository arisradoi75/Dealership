package com.exemple.companie.domain.booking;

import com.exemple.companie.domain.DDD;
import com.exemple.companie.domain.car.Car;

// DOMAIN SERVICE: regula de business care atinge DOUĂ agregate (Car și Booking) nu aparține
// niciunuia dintre ele, așa că stă aici. Tot Java pur: nu știe de baza de date sau de Spring.
@DDD.DomainService
public class CarRentalService {

    public Booking rent(Integer renterId, Car car, RentalPeriod period) {
        car.rent();
        return Booking.open(renterId, car.getId(), period, car.priceFor(period));
    }

    public void giveBack(Booking booking, Car car) {
        booking.complete();
        car.giveBack();
    }
}
