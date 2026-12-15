package com.exemple.companie.domain;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingStatus;
import com.exemple.companie.domain.booking.CarRentalService;
import com.exemple.companie.domain.booking.RentalPeriod;
import com.exemple.companie.domain.car.Car;
import com.exemple.companie.domain.car.CarType;
import com.exemple.companie.domain.exception.BusinessRuleViolationException;
import com.exemple.companie.domain.exception.ConflictException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

// Fără Spring, fără bază de date: regulile de business se testează direct, în milisecunde.
class RentalRulesTest {

    private final CarRentalService rental = new CarRentalService();
    private final LocalDate today = LocalDate.of(2030, 1, 10);

    @Test
    void electricCarGetsTenPercentDiscount() {
        Car tesla = car(CarType.ELECTRIC);

        assertEquals(180.0, tesla.priceFor(new RentalPeriod(today, today.plusDays(2))));
    }

    @Test
    void fuelCarGetsFiftyPercentSurcharge() {
        Car bmw = car(CarType.FUEL);

        assertEquals(300.0, bmw.priceFor(new RentalPeriod(today, today.plusDays(2))));
    }

    @Test
    void rentingMarksCarAsRentedAndOpensActiveBooking() {
        Car car = car(CarType.ELECTRIC);

        Booking booking = rental.rent(7, car, new RentalPeriod(today, today.plusDays(2)));

        assertTrue(car.isRented());
        assertEquals(BookingStatus.ACTIVE, booking.getStatus());
        assertEquals(180.0, booking.getTotalPrice());
        assertTrue(booking.isOwnedBy(7));
    }

    @Test
    void carCannotBeRentedTwice() {
        Car car = car(CarType.ELECTRIC);
        rental.rent(1, car, new RentalPeriod(today, today.plusDays(1)));

        assertThrows(ConflictException.class,
                () -> rental.rent(2, car, new RentalPeriod(today, today.plusDays(1))));
    }

    @Test
    void givingBackFreesTheCarAndCompletesTheBooking() {
        Car car = car(CarType.FUEL);
        Booking booking = rental.rent(1, car, new RentalPeriod(today, today.plusDays(1)));

        rental.giveBack(booking, car);

        assertFalse(car.isRented());
        assertEquals(BookingStatus.COMPLETED, booking.getStatus());
    }

    @Test
    void bookingCanBeCompletedOnlyOnce() {
        Car car = car(CarType.FUEL);
        Booking booking = rental.rent(1, car, new RentalPeriod(today, today.plusDays(1)));
        rental.giveBack(booking, car);

        assertThrows(ConflictException.class, () -> rental.giveBack(booking, car));
    }

    @Test
    void periodMustEndAfterItStarts() {
        assertThrows(BusinessRuleViolationException.class, () -> new RentalPeriod(today, today));
        assertThrows(BusinessRuleViolationException.class, () -> new RentalPeriod(today, today.minusDays(1)));
    }

    private static Car car(CarType type) {
        return Car.register("TM01AAA", "Brand", "Model", "alb", 2022, "x", 200, 100, type);
    }
}
