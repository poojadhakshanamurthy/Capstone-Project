package com.sfl.deliveryservice.controller;

import com.sfl.deliveryservice.dto.DeliveryDTO;
import com.sfl.deliveryservice.entity.Delivery;
import com.sfl.deliveryservice.exception.DeliveryNotFoundException;
import com.sfl.deliveryservice.exception.DroneNotAvailableException;
import com.sfl.deliveryservice.exception.LowBatteryException;
import com.sfl.deliveryservice.service.DeliveryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/deliveries")
public class DeliveryController {

    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    @PostMapping("/assign")
    public Delivery assignDrone(@RequestBody DeliveryDTO dto)
            throws DroneNotAvailableException, LowBatteryException {
        return service.assignDrone(dto);
    }

    @PutMapping("/{id}/start")
    public Delivery startDelivery(@PathVariable Long id)
            throws DeliveryNotFoundException {
        return service.startDelivery(id);
    }

    @PutMapping("/{id}/complete")
    public Delivery completeDelivery(@PathVariable Long id)
            throws DeliveryNotFoundException {
        return service.completeDelivery(id);
    }

    @GetMapping
    public List<Delivery> getAllDeliveries() {
        return service.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public Delivery getDeliveryById(@PathVariable Long id)
            throws DeliveryNotFoundException {
        return service.getDeliveryById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteDelivery(@PathVariable Long id)
            throws DeliveryNotFoundException {
        service.deleteDelivery(id);
        return "Delivery deleted successfully";
    }
}