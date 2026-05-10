package com.example.demo;

import com.example.demo.model.Route;
import com.example.demo.model.Station;
import com.example.demo.model.Train;
import com.example.demo.repository.IBookingRepository;
import com.example.demo.repository.IRouteRepository;
import com.example.demo.repository.IStationRepository;
import com.example.demo.repository.ITrainRepository;
import com.example.demo.service.IAdminService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final IAdminService adminService;
    private final IStationRepository stationRepo;
    private final ITrainRepository trainRepo;
    private final IBookingRepository bookingRepo;
    private final IRouteRepository routeRepo;

    public DataLoader(IAdminService adminService, IStationRepository stationRepo, ITrainRepository trainRepo, IBookingRepository bookingRepo, IRouteRepository routeRepo) {
        this.adminService = adminService;
        this.stationRepo = stationRepo;
        this.trainRepo = trainRepo;
        this.bookingRepo = bookingRepo;
        this.routeRepo = routeRepo;
    }

    @Override
    public void run(String... args) {
        try {
            bookingRepo.deleteAllInBatch();
            trainRepo.deleteAllInBatch();
            routeRepo.deleteAllInBatch();
            stationRepo.deleteAllInBatch();
            System.out.println("Database cleared");
        } catch (Exception e) {
            System.out.println("Cleanup skipped");
        }

        Station s1 = new Station("Bucharest");
        Station s2 = new Station("Ploiesti");
        Station s3 = new Station("Brasov");
        Station s4 = new Station("Sinaia");
        Station s5 = new Station("Constanta");
        Station s6 = new Station("Timisoara");
        Station s7 = new Station("Arad");
        Station s8 = new Station("Cluj-Napoca");
        Station s9 = new Station("Iasi");

        adminService.addStation(s1);
        adminService.addStation(s2);
        adminService.addStation(s3);
        adminService.addStation(s4);
        adminService.addStation(s5);
        adminService.addStation(s6);
        adminService.addStation(s7);
        adminService.addStation(s8);
        adminService.addStation(s9);

        Route r1 = new Route("R-NORTH", List.of(s1, s2, s4, s3));
        Route r2 = new Route("R-TRANSYLVANIA", List.of(s3, s8));
        Route r3 = new Route("R-WEST", List.of(s1, s6, s7));
        Route r4 = new Route("R-EAST", List.of(s1, s9));
        Route r5 = new Route("R-COAST", List.of(s1, s5));
        Route r6 = new Route("R-LINK", List.of(s8, s9));

        adminService.addRoute(r1);
        adminService.addRoute(r2);
        adminService.addRoute(r3);
        adminService.addRoute(r4);
        adminService.addRoute(r5);
        adminService.addRoute(r6);

        adminService.addTrain(new Train("IR1580", r1, 120));
        adminService.addTrain(new Train("IR1582", r1, 100));
        adminService.addTrain(new Train("R3001", r1, 200));

        adminService.addTrain(new Train("IR1741", r3, 150));
        adminService.addTrain(new Train("R7002", r3, 90));

        adminService.addTrain(new Train("IR1833", r2, 80));
        adminService.addTrain(new Train("R4005", r2, 60));

        adminService.addTrain(new Train("IR1661", r4, 110));
        adminService.addTrain(new Train("IR1921", r5, 140));
        adminService.addTrain(new Train("R8001", r5, 100));

        adminService.addTrain(new Train("IR1234", r6, 70));

        Train fullTrain = new Train("IR-BUSY", r5, 20);
        fullTrain.setReservedSeats(20);
        adminService.addTrain(fullTrain);

        Train delayedTrain1 = new Train("IR-DELAY-1", r1, 100);
        delayedTrain1.setDelayed(true);
        adminService.addTrain(delayedTrain1);

        Train delayedTrain2 = new Train("IR-DELAY-2", r3, 120);
        delayedTrain2.setDelayed(true);
        adminService.addTrain(delayedTrain2);

        System.out.println("System initialized with multiple routes and trains");
    }
}