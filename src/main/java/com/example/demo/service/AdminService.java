package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.Route;
import com.example.demo.model.Station;
import com.example.demo.model.Train;
import com.example.demo.repository.IBookingRepository;
import com.example.demo.repository.IRouteRepository;
import com.example.demo.repository.IStationRepository;
import com.example.demo.repository.ITrainRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService implements IAdminService {

    private final ITrainRepository trainRepo;
    private final IRouteRepository routeRepo;
    private final IStationRepository stationRepo;
    private final IBookingRepository bookingRepo;
    private final NotificationService notificationService;

    public AdminService(ITrainRepository trainRepo, IRouteRepository routeRepo,
                        IStationRepository stationRepo, IBookingRepository bookingRepo,
                        NotificationService notificationService) {
        this.trainRepo = trainRepo;
        this.routeRepo = routeRepo;
        this.stationRepo = stationRepo;
        this.bookingRepo = bookingRepo;
        this.notificationService = notificationService;
    }

    @Override
    public void addTrain(Train train) {
        trainRepo.save(train);
    }

    @Override
    public void addRoute(Route route) {
        routeRepo.save(route);
    }

    @Override
    public void addStation(Station station) {
        stationRepo.save(station);
    }

    @Override
    public List<Booking> getBookingsForTrain(String trainId) {
        return bookingRepo.findByTrainId(trainId);
    }

    @Override
    public void markTrainDelay(String trainId, boolean isDelayed) {
        Train train = trainRepo.findById(trainId)
                .orElseThrow(() -> new RuntimeException("Train " + trainId + " doesn't exist."));

        train.setDelayed(isDelayed);
        trainRepo.save(train);

        if (isDelayed) {
            List<Booking> bookings = bookingRepo.findByTrainId(trainId);
            for (Booking b : bookings) {
                notificationService.sendEmail(
                        b.getCustomerEmail(),
                        "!TRAIN DELAY:  " + trainId + "!",
                        "Hello, we would like to inform you that your booked train is delayed. Thank you for your understanding!"
                );
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}