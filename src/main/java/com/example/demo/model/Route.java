package com.example.demo.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "routes")
public class Route {

    @Id
    private String id;

    @ManyToMany(fetch = FetchType.EAGER)
    @OrderColumn(name = "station_index")
    @JoinTable(
            name = "route_stations",
            joinColumns = @JoinColumn(name = "route_id"),
            inverseJoinColumns = @JoinColumn(name = "station_id")
    )
    private List<Station> stations = new ArrayList<>();

    public Route() {}

    public Route(String id, List<Station> stations) {
        this.id = id;
        this.stations = stations;
    }

    public boolean containsStation(Station s) {
        return stations.contains(s);
    }

    public boolean isDirectionCorrect(Station start, Station end) {
        int startIndex = stations.indexOf(start);
        int endIndex = stations.indexOf(end);
        return startIndex != -1 && endIndex != -1 && startIndex < endIndex;
    }

    public String getId() { return id; }
    public List<Station> getStations() { return stations; }
}