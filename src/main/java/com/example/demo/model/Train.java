package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "trains")
public class Train {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    private int totalSeats;
    private int reservedSeats;
    private boolean delayed;

    public Train() {}

    public Train(String id, Route route, int totalSeats) {
        this.id = id;
        this.route = route;
        this.totalSeats = totalSeats;
        this.reservedSeats = 0;
        this.delayed = false;
    }

    public int getAvailableSeats() {
        return totalSeats - reservedSeats;
    }

    public String getId() { return id; }
    public Route getRoute() { return route; }
    public int getTotalSeats() { return totalSeats; }
    public int getReservedSeats() { return reservedSeats; }
    public void setReservedSeats(int reservedSeats) { this.reservedSeats = reservedSeats; }
    public boolean isDelayed() { return delayed; }
    public void setDelayed(boolean delayed) { this.delayed = delayed; }
}