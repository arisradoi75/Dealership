package com.exemple.companie.domain.booking;

import com.exemple.companie.domain.DDD;
import com.exemple.companie.domain.exception.ConflictException;

import java.time.LocalDate;

// AGGREGATE ROOT. Ține doar ID-urile mașinii și ale clientului, nu obiectele întregi:
// agregatele se referă între ele prin id.
@DDD.Aggregate
public class Booking {

    private Long id;
    private Integer renterId;
    private Long carId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalPrice;
    private BookingStatus status;

    // Cerut de Hibernate. Codul nostru nu-l folosește.
    protected Booking() {
    }

    public static Booking open(Integer renterId, Long carId, RentalPeriod period, double totalPrice) {
        Booking booking = new Booking();
        booking.renterId = renterId;
        booking.carId = carId;
        booking.startDate = period.start();
        booking.endDate = period.end();
        booking.totalPrice = totalPrice;
        booking.status = BookingStatus.ACTIVE;
        return booking;
    }

    // Rezervarea își schimbă singură starea, și își apără regula: o rezervare se încheie o singură dată.
    public void complete() {
        if (status != BookingStatus.ACTIVE) {
            throw new ConflictException("Booking is not active");
        }
        status = BookingStatus.COMPLETED;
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

    public Long getCarId() {
        return carId;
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
