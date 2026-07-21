package com.sfl.droneservice.controller;

import com.sfl.droneservice.dto.DroneDTO;
import com.sfl.droneservice.entity.Drone;
import com.sfl.droneservice.service.DroneService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drones")
public class DroneController {

    private final DroneService service;

    public DroneController(DroneService service) {
        this.service = service;
    }

    @PostMapping
    public Drone registerDrone(@RequestBody DroneDTO dto) {
        return service.registerDrone(dto);
    }

    @GetMapping
    public List<Drone> getAllDrones() {
        return service.getAllDrones();
    }

    @GetMapping("/{id}")
    public Drone getDrone(@PathVariable Long id) {
        return service.getDroneById(id);
    }

    @PutMapping("/{id}")
    public Drone updateDrone(
            @PathVariable Long id,
            @RequestBody DroneDTO dto) {
        return service.updateDrone(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteDrone(
            @PathVariable Long id) {
        service.deleteDrone(id);
        return "Drone deleted successfully";
    }
}