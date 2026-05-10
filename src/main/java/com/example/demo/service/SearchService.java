package com.example.demo.service;

import com.example.demo.model.Route;
import com.example.demo.model.Station;
import com.example.demo.model.Train;
import com.example.demo.repository.IRouteRepository;
import com.example.demo.repository.IStationRepository;
import com.example.demo.repository.ITrainRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SearchService implements ISearchService {
    private final IStationRepository stationRepo;
    private final IRouteRepository routeRepo;
    private final ITrainRepository trainRepo;

    public SearchService(IStationRepository stationRepo, IRouteRepository routeRepo, ITrainRepository trainRepo) {
        this.stationRepo = stationRepo;
        this.routeRepo = routeRepo;
        this.trainRepo = trainRepo;
    }

    @Override
    public List<Train> findDirectTrains(String startName, String endName) {
        Optional<Station> start = stationRepo.findByName(startName);
        Optional<Station> end = stationRepo.findByName(endName);

        if (start.isEmpty() || end.isEmpty()) return new ArrayList<>();

        List<Train> allTrains = trainRepo.findAll();
        List<Train> results = new ArrayList<>();

        for (Train train : allTrains) {
            Route route = train.getRoute();
            if (route.isDirectionCorrect(start.get(), end.get())) {
                results.add(train);
            }
        }
        return results;
    }

    @Override
    public String findConnectingTrains(String startName, String endName) {
        Optional<Station> startOpt = stationRepo.findByName(startName);
        Optional<Station> endOpt = stationRepo.findByName(endName);

        if (startOpt.isEmpty() || endOpt.isEmpty()) return "One of the stations doesn't exist.";

        Station start = startOpt.get();
        Station end = endOpt.get();
        List<Route> routesFromStart = routeRepo.findByStation(start);
        List<Route> routesToEnd = routeRepo.findByStation(end);

        for (Route r1 : routesFromStart) {
            for (Route r2 : routesToEnd) {
                if (r1.equals(r2)) continue;

                for (Station common : r1.getStations()) {
                    if (r2.containsStation(common)) {
                        if (r1.isDirectionCorrect(start, common) && r2.isDirectionCorrect(common, end)) {
                            return common.getName() + "|" + r1.getId() + "|" + r2.getId();
                        }
                    }
                }
            }
        }
        return "No connection found, not even with a transfer.";
    }
}