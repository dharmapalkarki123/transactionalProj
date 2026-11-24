package com.optimisticaandpessimistic.controller;

import com.optimisticaandpessimistic.Entity.Seat;
import com.optimisticaandpessimistic.Services.SeatBookingServices;
import com.optimisticaandpessimistic.Services.SeatBookingTestWithThread;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/booking")
public class SeatBookedController {

    private final SeatBookingServices seatBookingServices;
    private final SeatBookingTestWithThread seatBookingTestWithThread;
    public SeatBookedController(SeatBookingServices seatBookingServices, SeatBookingTestWithThread seatBookingTestWithThread) {

        this.seatBookingServices = seatBookingServices;
        this.seatBookingTestWithThread = seatBookingTestWithThread;
    }


    @GetMapping("/optimistic/{seatId}")
    public String BookeSeat(@PathVariable Long seatId) throws InterruptedException {
         seatBookingTestWithThread.optimisticTest(seatId);
    return "Optimistic Test Passed";
    }

}
