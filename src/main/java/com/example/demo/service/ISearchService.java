package com.example.demo.service;

import com.example.demo.model.Train;

import java.util.List;

public interface ISearchService {
    List<Train> findDirectTrains(String startStationName, String endStationName);
    String findConnectingTrains(String startStationName, String endStationName);
}
