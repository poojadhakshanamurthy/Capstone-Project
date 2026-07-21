package com.sfl.droneservice.service;

import com.sfl.droneservice.dto.DroneDTO;
import com.sfl.droneservice.entity.Drone;
import com.sfl.droneservice.exception.LowBatteryException;
import com.sfl.droneservice.repository.DroneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DroneServiceImpl implements DroneService {

    private final DroneRepository repository;

    public DroneServiceImpl(DroneRepository repository) {
        this.repository = repository;
    }

    @Override
    public Drone registerDrone(DroneDTO dto) {

        if (dto.getBatteryLevel() < 30) {
            throw new LowBatteryException("Battery must be at least 30%");
        }

        Drone drone = new Drone();

        drone.setDroneId(dto.getDroneId());
        drone.setBatteryLevel(dto.getBatteryLevel());
        drone.setPayloadCapacity(dto.getPayloadCapacity());
        drone.setCurrentLocation(dto.getCurrentLocation());
        drone.setAvailable(dto.isAvailable());

        return repository.save(drone);
    }

    @Override
    public List<Drone> getAllDrones() {
        return repository.findAll();
    }

    @Override
    public Drone getDroneById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drone not found"));
    }

    @Override
    public Drone updateDrone(Long id, DroneDTO dto) {

        Drone drone = getDroneById(id);

        if (dto.getBatteryLevel() < 30) {
            throw new LowBatteryException("Battery must be at least 30%");
        }

        drone.setDroneId(dto.getDroneId());
        drone.setBatteryLevel(dto.getBatteryLevel());
        drone.setPayloadCapacity(dto.getPayloadCapacity());
        drone.setCurrentLocation(dto.getCurrentLocation());
        drone.setAvailable(dto.isAvailable());

        return repository.save(drone);
    }

    @Override
    public void deleteDrone(Long id) {

        Drone drone = getDroneById(id);
        repository.delete(drone);
    }
}