
package com.optimisticaandpessimistic.Services;

import com.optimisticaandpessimistic.Entity.Seat;
import org.springframework.stereotype.Service;

@Service
public class SeatBookingWithPessimisticTest {

    // Service class responsible for handling seat booking with pessimistic locking.
    private final SeatBookingServices seatBookingServices;

    // Constructor injection to initialize the booking service.
    public SeatBookingWithPessimisticTest(SeatBookingServices seatBookingServices) {
        this.seatBookingServices = seatBookingServices;
    }

    // Simulates two threads attempting to book the same seat simultaneously.
    public void pessimisticLockTest(Long seatId) throws InterruptedException {

        // First thread attempts to book the requested seat.
        Thread th1 = new Thread(() -> {
            try {
                System.out.println(Thread.currentThread().getName()
                        + " is attempting to book seat ID: " + seatId);

                // Calls the service method that acquires a pessimistic database lock.
                seatBookingServices.bookedSeatPessimitic(seatId);

                System.out.println(Thread.currentThread().getName()
                        + " successfully booked seat ID: " + seatId);

            } catch (Exception e) {
                System.out.println(Thread.currentThread().getName()
                        + " failed to book seat ID: " + seatId
                        + ". Reason: " + e.getMessage());
            }
        });

        // Second thread attempts to book the same seat.
        Thread th2 = new Thread(() -> {
            try {
                System.out.println(Thread.currentThread().getName()
                        + " is attempting to book seat ID: " + seatId);

                // Waits for the database lock if the first thread already holds it.
                seatBookingServices.bookedSeatPessimitic(seatId);

                System.out.println(Thread.currentThread().getName()
                        + " successfully booked seat ID: " + seatId);

            } catch (Exception e) {
                System.out.println(Thread.currentThread().getName()
                        + " failed to book seat ID: " + seatId
                        + ". Reason: " + e.getMessage());
            }
        });

        // Starts both threads so they can execute concurrently.
        th1.start();
        th2.start();

        // Waits until both booking threads finish execution.
        th1.join();
        th2.join();
    }
}
