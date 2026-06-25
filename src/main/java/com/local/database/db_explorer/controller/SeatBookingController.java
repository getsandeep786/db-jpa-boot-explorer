package com.local.database.db_explorer.controller;


import com.local.database.db_explorer.service.OptimisticSeatBookingService;
import com.local.database.db_explorer.service.PessimisticSeatBookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/seat/booking")
@RequiredArgsConstructor
public class SeatBookingController {

    private final OptimisticSeatBookingService optimisticSeatBookingService;

    private final PessimisticSeatBookingService pessimisticSeatBookingService;


    @GetMapping("/optimistic/{seatId}")
    public String testOptimistic(@PathVariable Long seatId) throws InterruptedException {
        optimisticSeatBookingService.testOptimisticLocking(seatId);
        return "Optimistic locking test started! Check logs for results.";
    }

    @GetMapping("/pessimistic/{seatId}")
    public String testPessimistic(@PathVariable Long seatId) throws InterruptedException {
        pessimisticSeatBookingService.testPessimisticLocking(seatId);
        return "Pessimistic locking test started! Check logs for results.";
    }
}
