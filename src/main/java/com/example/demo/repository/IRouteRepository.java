package com.example.demo.repository;

import com.example.demo.model.Route;
import com.example.demo.model.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IRouteRepository extends JpaRepository<Route, String> {

    @Query("SELECT r FROM Route r JOIN r.stations s WHERE s = :station")
    List<Route> findByStation(@Param("station") Station station);
}