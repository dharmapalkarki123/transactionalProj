package com.optimisticaandpessimistic.Services;


import com.optimisticaandpessimistic.Entity.Seat;
import com.optimisticaandpessimistic.Repositories.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service

public class SeatBookingServices {
    private final SeatRepository seatRepository;

    public SeatBookingServices(SeatRepository seatRepository){
        this.seatRepository=seatRepository;
    }


    @Transactional
    public Seat bookedSeat(Long seatId){


       Seat bookedSeat= seatRepository.findById(seatId).orElseThrow(()->new RuntimeException("No seat is found with given "+seatId));
        System.out.println(Thread.currentThread().getName()+" fetch seat with version: " +bookedSeat.getCount());

       if(bookedSeat.isBooked()){
        throw new RuntimeException("Seat is already booked");

       }

       bookedSeat.setBooked(true);

        return seatRepository.save(bookedSeat);

    }


    @Transactional
    public void bookedSeatPessimitic(Long seatId){

        System.out.println(Thread.currentThread().getName()+" attempting to fetch the seat");

       //Acquire Pessimitic lock
        Seat bookedSeat= seatRepository.findByIdAndLock(seatId);
        System.out.println(Thread.currentThread().getName()+" acquire lock for the: " +seatId);

        if(bookedSeat.isBooked()){
            System.out.println(Thread.currentThread().getName()+" Faileld to booked the seat with : " +seatId);
            throw new RuntimeException("Seat is already booked");

        }

        System.out.println(Thread.currentThread().getName()+" booking the seat:" +seatId);
        bookedSeat.setBooked(true);

        seatRepository.save(bookedSeat);
        System.out.println(Thread.currentThread().getName()+" sucessfully seat is booked with Id:" +seatId);


    }



}
