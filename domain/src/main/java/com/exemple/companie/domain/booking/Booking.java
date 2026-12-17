package com.exemple.companie.domain.booking;

import com.exemple.companie.domain.DDD;
import com.exemple.companie.domain.car.Car;
import com.exemple.companie.domain.exception.ConflictException;
import com.exemple.companie.domain.motorcycle.Motorcycle;

import java.time.LocalDate;

// AGGREGATE ROOT. Ține vehiculul rezervat (mașină SAU motocicletă), iar clientul doar prin id.
@DDD.Aggregate
public class Booking {

    private Long id;
    private Integer renterId;
    private Car car;
    private Motorcycle motorcycle;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalPrice;
    private BookingStatus status;

    protected Booking() {
    }

    public static Booking open(Integer renterId, Car car, RentalPeriod period) {
        car.rent(); // aruncă eroare dacă mașina e deja închiriată
        Booking booking = newActive(renterId, period, car.priceFor(period));
        booking.car = car;
        return booking;
    }

    public static Booking open(Integer renterId, Motorcycle motorcycle, RentalPeriod period) {
        motorcycle.rent();
        Booking booking = newActive(renterId, period, motorcycle.priceFor(period));
        booking.motorcycle = motorcycle;
        return booking;
    }

    private static Booking newActive(Integer renterId, RentalPeriod period, double totalPrice) {
        Booking booking = new Booking();
        booking.renterId = renterId;
        booking.startDate = period.start();
        booking.endDate = period.end();
        booking.totalPrice = totalPrice;
        booking.status = BookingStatus.ACTIVE;
        return booking;
    }

    // Încheie rezervarea și eliberează vehiculul. O rezervare se încheie o singură dată.
    public void complete() {
        if (status != BookingStatus.ACTIVE) {
            throw new ConflictException("Booking is not active");
        }
        status = BookingStatus.COMPLETED;
        if (car != null) {
            car.giveBack();
        } else {
            motorcycle.giveBack();
        }
    }

    public boolean isOwnedBy(Integer userId) {
        return renterId.equals(userId);
    }

    public Long getId() {
        return id;
    }

    public Integer getRenterId() {
        return renterId;
    }

    public Car getCar() {
        return car;
    }

    // null dacă rezervarea e pentru o motocicletă
    public Long getCarId() {
        return car == null ? null : car.getId();
    }

    public Motorcycle getMotorcycle() {
        return motorcycle;
    }

    // null dacă rezervarea e pentru o mașină
    public Long getMotorcycleId() {
        return motorcycle == null ? null : motorcycle.getId();
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public BookingStatus getStatus() {
        return status;
    }
}
