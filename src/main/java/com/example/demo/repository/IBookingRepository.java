package com.example.demo.repository;

import com.example.demo.model.Booking;
import com.example.demo.model.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IBookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByTrain(Train train);
    List<Booking> findByTrainId(String trainId);
}