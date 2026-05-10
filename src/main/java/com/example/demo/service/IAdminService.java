package com.example.demo.service;


import com.example.demo.model.Booking;
import com.example.demo.model.Route;
import com.example.demo.model.Station;
import com.example.demo.model.Train;

import java.util.List;

public interface IAdminService {
    void addTrain(Train train);
    void addRoute(Route route);
    void addStation(Station station);
    List<Booking> getBookingsForTrain(String trainId);
    void markTrainDelay(String trainId, boolean isDelayed);
}
