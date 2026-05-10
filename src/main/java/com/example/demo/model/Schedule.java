package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "schedules")
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "train_id", nullable = false)
    private Train train;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "schedule_times", joinColumns = @JoinColumn(name = "schedule_id"))
    @MapKeyJoinColumn(name = "station_id")
    @Column(name = "arrival_time")
    private Map<Station, LocalTime> stopTimes = new HashMap<>();

    public Schedule() {}

    public Schedule(Train train, Map<Station, LocalTime> stopTimes) {
        this.train = train;
        this.stopTimes = stopTimes;
    }

    public Train getTrain() { return train; }
    public LocalTime getTimeForStation(Station s) { return stopTimes.get(s); }
}