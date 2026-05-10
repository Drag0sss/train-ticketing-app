package com.example.demo.service;

import com.example.demo.exception.OverbookingException;

public interface IBookingService {
    void reserveTickets(String customerEmail, String trainId, int numSeats,
                        String fromStationName, String toStationName) throws OverbookingException;
}