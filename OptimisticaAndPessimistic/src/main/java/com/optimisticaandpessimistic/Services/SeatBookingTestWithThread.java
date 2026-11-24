//package com.optimisticaandpessimistic.Services;
//
//import com.optimisticaandpessimistic.Entity.Seat;
//import org.springframework.stereotype.Service;
//
//@Service
//public class SeatBookingTestWithThread {
//
//    private final SeatBookingServices seatBookingServices;
//
//    public SeatBookingTestWithThread(SeatBookingServices seatBookingServices) {
//        this.seatBookingServices = seatBookingServices;
//    }
//
//    public void optimisticTest(Long seatId) throws InterruptedException {
//        Thread th1 = new Thread(() -> {
//            try {
//                System.out.println(Thread.currentThread().getName() + " is attempting to book seat: " + seatId);
//
//                Seat seat = seatBookingServices.bookedSeat(seatId);
//
//
//            } catch (Exception e) {
//
//                System.out.println(Thread.currentThread().getName()+": " + "failed :" + e.getMessage());
//
//            }
//
//        });
//
//
//        Thread th2 = new Thread(() -> {
//            try {
//                System.out.println(Thread.currentThread().getName() + " is attempting to book seat: " + seatId);
//
//                seatBookingServices.bookedSeat(seatId);
//            } catch (Exception e) {
//
//                System.out.println(Thread.currentThread().getName()+" :" + "failed :" + e.getMessage());
//
//            }
//
//        });
//        th1.start();
//        th2.start();
//        th1.join();
//        th2.join();
//
//
//
//    }
//
//}


package com.optimisticaandpessimistic.Services;

import com.optimisticaandpessimistic.Entity.Seat;
import org.springframework.stereotype.Service;

@Service
public class SeatBookingTestWithThread {

    private final SeatBookingServices seatBookingServices;

    public SeatBookingTestWithThread(SeatBookingServices seatBookingServices) {
        this.seatBookingServices = seatBookingServices;
    }

    public void optimisticTest(Long seatId) throws InterruptedException {

        int numberOfThreads = 1000;

        Thread[] threads = new Thread[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++) {

            threads[i] = new Thread(() -> {
                try {
                    System.out.println(
                            Thread.currentThread().getName()
                                    + " is attempting to book seat: " + seatId
                    );

                    Seat seat = seatBookingServices.bookedSeat(seatId);
                    System.out.println("*****************************");
                    System.out.println(
                            Thread.currentThread().getName()
                                    + " successfully booked seat!"+seatId
                    );
                    System.out.println("*****************************");

                } catch (Exception e) {
                    System.out.println(
                            Thread.currentThread().getName()
                                    + " failed: " + e.getMessage()
                    );
                }
            });

            threads[i].start();
        }

        // Wait until all threads finish
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
