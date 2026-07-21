package com.sfl.deliveryservice.service;

import com.sfl.deliveryservice.dto.DeliveryDTO;
import com.sfl.deliveryservice.entity.Delivery;
import com.sfl.deliveryservice.exception.DeliveryNotFoundException;
import com.sfl.deliveryservice.exception.DroneNotAvailableException;
import com.sfl.deliveryservice.exception.LowBatteryException;

import java.util.List;

public interface DeliveryService {

    Delivery createDelivery(DeliveryDTO dto);

    Delivery assignDrone(DeliveryDTO dto)
            throws DroneNotAvailableException, LowBatteryException;

    Delivery startDelivery(Long id)
            throws DeliveryNotFoundException;

    Delivery completeDelivery(Long id)
            throws DeliveryNotFoundException;

    List<Delivery> getAllDeliveries();

    Delivery getDeliveryById(Long id)
            throws DeliveryNotFoundException;

    void deleteDelivery(Long id)
            throws DeliveryNotFoundException;
}