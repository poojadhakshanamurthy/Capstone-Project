package com.sfl.droneservice.repository;

import com.sfl.droneservice.entity.Drone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DroneRepository extends JpaRepository<Drone, Long> {

    Optional<Drone> findByDroneId(String droneId);
}
