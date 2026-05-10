package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerEmail;
    private int requestedSeats;

    @ManyToOne
    @JoinColumn(name = "train_id", nullable = false)
    private Train train;

    @ManyToOne
    @JoinColumn(name = "departure_station_id")
    private Station departureStation;

    @ManyToOne
    @JoinColumn(name = "arrival_station_id")
    private Station arrivalStation;

    public Booking() {}

    public Booking(String email, Train train, int seats, Station from, Station to) {
        this.customerEmail = email;
        this.train = train;
        this.requestedSeats = seats;
        this.departureStation = from;
        this.arrivalStation = to;
    }

    public Long getId() { return id; }
    public String getCustomerEmail() { return customerEmail; }
    public int getRequestedSeats() { return requestedSeats; }
}