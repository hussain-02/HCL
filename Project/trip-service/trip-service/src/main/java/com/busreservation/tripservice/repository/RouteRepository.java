package com.busreservation.tripservice.repository;

import com.busreservation.tripservice.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RouteRepository extends JpaRepository<Route, UUID> {
}
