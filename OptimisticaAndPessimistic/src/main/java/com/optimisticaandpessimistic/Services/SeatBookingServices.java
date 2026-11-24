package com.optimisticaandpessimistic.Services;


import com.optimisticaandpessimistic.Entity.Seat;
import com.optimisticaandpessimistic.Repositories.SeatRepository;
import org.springframework.stereotype.Service;

@Service

public class SeatBookingServices {
    private final SeatRepository seatRepository;

    public SeatBookingServices(SeatRepository seatRepository){
        this.seatRepository=seatRepository;
    }


    public Seat bookedSeat(Long seatId){


       Seat bookedSeat= seatRepository.findById(seatId).orElseThrow(()->new RuntimeException("No seat is found with given "+seatId));
        System.out.println(Thread.currentThread().getName()+" fetch seat with version: " +bookedSeat.getCount());

       if(bookedSeat.isBooked()){
        throw new RuntimeException("Seat is already booked");

       }

       bookedSeat.setBooked(true);

        return seatRepository.save(bookedSeat);

    }

}
