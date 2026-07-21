package com.sfl.routeservice.service;

import com.sfl.routeservice.dto.RouteDTO;
import com.sfl.routeservice.entity.Route;
import com.sfl.routeservice.exception.BadWeatherException;
import com.sfl.routeservice.exception.OutOfRangeException;
import com.sfl.routeservice.exception.RouteNotFoundException;
import com.sfl.routeservice.repository.RouteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteServiceImpl implements RouteService {

    private final RouteRepository repository;

    public RouteServiceImpl(RouteRepository repository) {
        this.repository = repository;
    }

    @Override
    public Route createRoute(RouteDTO dto) {

        if (!dto.getWeather().equalsIgnoreCase("CLEAR")) {
            throw new BadWeatherException("Weather is not suitable for delivery");
        }

        if (dto.getDistance() > dto.getDroneRange()) {
            throw new OutOfRangeException("Destination is beyond drone range");
        }

        Route route = new Route();

        route.setPackageId(dto.getPackageId());
        route.setSourceLocation(dto.getSourceLocation());
        route.setDestinationLocation(dto.getDestinationLocation());
        route.setDistance(dto.getDistance());
        route.setWeather(dto.getWeather());
        route.setDroneRange(dto.getDroneRange());

        return repository.save(route);
    }

    @Override
    public List<Route> getAllRoutes() {
        return repository.findAll();
    }

    @Override
    public Route getRouteById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RouteNotFoundException("Route not found"));
    }

    @Override
    public Route updateRoute(Long id, RouteDTO dto) {

        Route route = getRouteById(id);

        if (!dto.getWeather().equalsIgnoreCase("CLEAR")) {
            throw new BadWeatherException("Weather is not suitable for delivery");
        }

        if (dto.getDistance() > dto.getDroneRange()) {
            throw new OutOfRangeException("Destination is beyond drone range");
        }

        route.setSourceLocation(dto.getSourceLocation());
        route.setDestinationLocation(dto.getDestinationLocation());
        route.setDistance(dto.getDistance());
        route.setWeather(dto.getWeather());
        route.setDroneRange(dto.getDroneRange());

        return repository.save(route);
    }

    @Override
    public void deleteRoute(Long id) {

        Route route = getRouteById(id);

        repository.delete(route);
    }
}