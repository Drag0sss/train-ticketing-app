package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.Station;
import com.example.demo.model.Train;
import com.example.demo.repository.IBookingRepository;
import com.example.demo.repository.IStationRepository;
import com.example.demo.repository.ITrainRepository;
import com.example.demo.exception.OverbookingException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class BookingService implements IBookingService {
    private final IBookingRepository bookingRepo;
    private final ITrainRepository trainRepo;
    private final IStationRepository stationRepo;
    private final NotificationService notificationService;

    public BookingService(IBookingRepository bookingRepo, ITrainRepository trainRepo,
                          IStationRepository stationRepo, NotificationService notificationService) {
        this.bookingRepo = bookingRepo;
        this.trainRepo = trainRepo;
        this.stationRepo = stationRepo;
        this.notificationService = notificationService;
    }

    @Override
    public synchronized void reserveTickets(String email, String trainId, int numSeats,
                                            String fromName, String toName) throws OverbookingException {

        Train train = trainRepo.findById(trainId)
                .orElseThrow(() -> new EntityNotFoundException("Train wasn't found."));

        Station from = stationRepo.findByName(fromName)
                .orElseThrow(() -> new EntityNotFoundException("Leaving station wasn't found."));

        Station to = stationRepo.findByName(toName)
                .orElseThrow(() -> new EntityNotFoundException("Arrival station wasn't found."));

        if (train.getAvailableSeats() < numSeats) {
            throw new RuntimeException("Not enough seats available on train: " + trainId);
        }

        train.setReservedSeats(train.getReservedSeats() + numSeats);
        trainRepo.save(train);

        Booking newBooking = new Booking(email, train, numSeats, from, to);
        bookingRepo.save(newBooking);

        String message = String.format(
                "Hello!\nYour reservation for %d seats on train %s (%s -> %s) has been confirmed.",
                numSeats, trainId, fromName, toName
        );
        notificationService.sendEmail(email, "Train Booking Confirmation", message);
    }
}