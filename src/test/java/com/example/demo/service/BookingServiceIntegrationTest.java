package com.example.demo.integration;

import com.example.demo.model.Train;
import com.example.demo.repository.ITrainRepository;
import com.example.demo.service.IBookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class BookingIntegrationTest {

    @Autowired
    private IBookingService bookingService;

    @Autowired
    private ITrainRepository trainRepo;

    @Test
    void testRealBookingFlow() {
        String trainId = "IR1580";
        Train trainBefore = trainRepo.findById(trainId).orElseThrow();
        int initialSeats = trainBefore.getReservedSeats();

        bookingService.reserveTickets("integration@test.com", trainId, 5, "Bucharest", "Brasov");

        Train trainAfter = trainRepo.findById(trainId).orElseThrow();
        assertEquals(initialSeats + 5, trainAfter.getReservedSeats());

        System.out.println("Integration Test: Database successfully updated!");
    }
}