package com.sfl.deliveryservice.service;

import com.sfl.deliveryservice.dto.DeliveryDTO;
import com.sfl.deliveryservice.entity.Delivery;
import com.sfl.deliveryservice.exception.DeliveryNotFoundException;
import com.sfl.deliveryservice.exception.DroneNotAvailableException;
import com.sfl.deliveryservice.exception.LowBatteryException;
import com.sfl.deliveryservice.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    @Override
    public Delivery createDelivery(DeliveryDTO dto) {

        Delivery delivery = new Delivery();
        delivery.setDroneId(dto.getDroneId());
        delivery.setPackageId(dto.getPackageId());
        delivery.setRouteId(dto.getRouteId());
        delivery.setStatus(dto.getStatus());
        delivery.setAssignedTime(LocalDateTime.now());

        return deliveryRepository.save(delivery);
    }

    @Override
    public Delivery assignDrone(DeliveryDTO dto)
            throws DroneNotAvailableException, LowBatteryException {

        Delivery delivery = new Delivery();
        delivery.setDroneId(dto.getDroneId());
        delivery.setPackageId(dto.getPackageId());
        delivery.setRouteId(dto.getRouteId());
        delivery.setStatus("ASSIGNED");
        delivery.setAssignedTime(LocalDateTime.now());

        return deliveryRepository.save(delivery);
    }

    @Override
    public Delivery startDelivery(Long id)
            throws DeliveryNotFoundException {

        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() ->
                        new DeliveryNotFoundException("Delivery not found with id: " + id));

        delivery.setStatus("IN_TRANSIT");

        return deliveryRepository.save(delivery);
    }

    @Override
    public Delivery completeDelivery(Long id)
            throws DeliveryNotFoundException {

        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() ->
                        new DeliveryNotFoundException("Delivery not found with id: " + id));

        delivery.setStatus("DELIVERED");

        return deliveryRepository.save(delivery);
    }

    @Override
    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    @Override
    public Delivery getDeliveryById(Long id)
            throws DeliveryNotFoundException {

        return deliveryRepository.findById(id)
                .orElseThrow(() ->
                        new DeliveryNotFoundException("Delivery not found with id: " + id));
    }

    @Override
    public void deleteDelivery(Long id)
            throws DeliveryNotFoundException {

        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() ->
                        new DeliveryNotFoundException("Delivery not found with id: " + id));

        deliveryRepository.delete(delivery);
    }
}