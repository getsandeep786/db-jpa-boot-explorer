package com.local.database.db_explorer.service;

import com.local.database.db_explorer.model.entity.Seat;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OptimisticSeatBookingService {

    private final MovieSeatBookingService movieSeatBookingService;

    public void testOptimisticLocking(Long seatId) throws InterruptedException {

        // 2 thread

        Thread th1 = new Thread(() -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is attempting to book the seat");
                Seat seat = movieSeatBookingService.bookSeatWithOptimistic(seatId);
                System.out.println(Thread.currentThread().getName() + " successfully booked the seat with version " + seat.getVersion());
            } catch (OptimisticLockingFailureException ex) {
                System.out.println(Thread.currentThread().getName() + " failed : " + ex.getMessage());
            }
        });

        Thread th2 = new Thread(() -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is attempting to book the seat");
                Seat seat = movieSeatBookingService.bookSeatWithOptimistic(seatId);
                System.out.println(Thread.currentThread().getName() + " successfully booked the seat with version " + seat.getVersion());
            } catch (OptimisticLockingFailureException ex) {
                System.out.println(Thread.currentThread().getName() + " failed : " + ex.getMessage());
            }
        });

        th1.start();
        th2.start();
        th1.join();
        th2.join();
    }

}
