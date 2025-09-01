package com.moveinsync.assignment;

import com.moveinsync.assignment.entity.Route;
import com.moveinsync.assignment.entity.Trip;
import com.moveinsync.assignment.repository.RouteRepository;
import com.moveinsync.assignment.repository.TripRepository;
import com.moveinsync.assignment.service.BookingService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDateTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class BookingServiceConcurrencyTest {

    @Autowired BookingService bookingService;
    @Autowired RouteRepository routeRepository;
    @Autowired TripRepository tripRepository;

    Long tripId;

    @BeforeEach
    void setup() {
        Route r = routeRepository.save(new Route("Test", "A", "B"));
        Trip t = tripRepository.save(new Trip(r, LocalDateTime.now().plusHours(1), 2));
        tripId = t.getId();
    }

    @Test
    void concurrentBookingsNeverOverbook() throws Exception {
        int threads = 5;
        ExecutorService ex = Executors.newFixedThreadPool(threads);
        CountDownLatch ready = new CountDownLatch(threads);
        CountDownLatch go = new CountDownLatch(1);

        for (int i = 0; i < threads; i++) {
            final int idx = i;
            ex.submit(() -> {
                try {
                    ready.countDown();
                    go.await();
                    bookingService.createBooking(tripId, "P"+idx, "p"+idx+"@ex.com");
                } catch (Exception ignored) {}
            });
        }

        ready.await(2, TimeUnit.SECONDS);
        go.countDown();
        ex.shutdown();
        ex.awaitTermination(5, TimeUnit.SECONDS);

        var bookings = bookingService.getBookingsByTrip(tripId);
        Assertions.assertEquals(2, bookings.size(), "Should not exceed capacity 2");
    }
}
