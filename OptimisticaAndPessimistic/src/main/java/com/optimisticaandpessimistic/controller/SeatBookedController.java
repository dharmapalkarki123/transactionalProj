package com.optimisticaandpessimistic.controller;

import com.optimisticaandpessimistic.Entity.Seat;
import com.optimisticaandpessimistic.Services.SeatBookingServices;
import com.optimisticaandpessimistic.Services.SeatBookingTestWithThread;
import com.optimisticaandpessimistic.Services.SeatBookingWithPessimisticTest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/booking")
public class SeatBookedController {

    private final SeatBookingServices seatBookingServices;
    private final SeatBookingTestWithThread seatBookingTestWithThread;
    private final SeatBookingWithPessimisticTest seatBookingWithPessimisticTest;
    public SeatBookedController(SeatBookingServices seatBookingServices,
                                SeatBookingTestWithThread seatBookingTestWithThread,
                                SeatBookingWithPessimisticTest seatBookingWithPessimisticTest) {

        this.seatBookingServices = seatBookingServices;
        this.seatBookingTestWithThread = seatBookingTestWithThread;
        this.seatBookingWithPessimisticTest = seatBookingWithPessimisticTest;
    }


    @GetMapping("/optimistic/{seatId}")
    public String BookeSeat(@PathVariable Long seatId) throws InterruptedException {
         seatBookingTestWithThread.optimisticTest(seatId);
    return "Optimistic Test Passed";
    }

    @GetMapping("/pisimistic/{seatId}")
    public String BookeSeatPessimistic(@PathVariable Long seatId) throws InterruptedException {
        seatBookingWithPessimisticTest.pessimisticLockTest(seatId);
        return "Optimistic Test Passed";
    }

}
