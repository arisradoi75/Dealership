package com.exemple.companie.batch;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingRepository;
import com.exemple.companie.event.booking.BookingOverdueEvent;
import com.exemple.companie.event.DomainEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

// Jobul de dimineață: caută rezervările al căror termen a trecut dar mașina nu a fost returnată
// și anunță fiecare caz printr-un eveniment. Nu modifică nimic în baza de date.
@Component
@ConditionalOnProperty(name = "app.batch.enabled", havingValue = "true", matchIfMissing = true)
public class OverdueBookingsJob {

    private static final Logger log = LoggerFactory.getLogger(OverdueBookingsJob.class);

    private final BookingRepository bookingRepository;
    private final DomainEventPublisher events;

    public OverdueBookingsJob(BookingRepository bookingRepository, DomainEventPublisher events) {
        this.bookingRepository = bookingRepository;
        this.events = events;
    }

    // În fiecare zi la 08:00 (se poate schimba din app.batch.overdue-cron).
    @Scheduled(cron = "${app.batch.overdue-cron:0 0 8 * * *}")
    public int reportOverdueBookings() {
        List<Booking> overdue = bookingRepository.findActiveEndedBefore(LocalDate.now());
        overdue.forEach(booking -> events.publish(new BookingOverdueEvent(
                booking.getId(), booking.getRenterId(), booking.getCarId(), booking.getEndDate())));
        log.info("Overdue bookings job: {} booking(s) past their end date", overdue.size());
        return overdue.size();
    }
}
