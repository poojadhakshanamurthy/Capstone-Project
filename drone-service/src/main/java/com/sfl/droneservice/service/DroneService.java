package com.sfl.droneservice.service;

import com.sfl.droneservice.dto.DroneDTO;
import com.sfl.droneservice.entity.Drone;

import java.util.List;

public interface DroneService {

    Drone registerDrone(DroneDTO droneDTO);

    List<Drone> getAllDrones();

    Drone getDroneById(Long id);

    Drone updateDrone(Long id, DroneDTO droneDTO);

    void deleteDrone(Long id);
}
