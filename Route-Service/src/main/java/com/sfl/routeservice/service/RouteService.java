package com.sfl.routeservice.service;

import com.sfl.routeservice.dto.RouteDTO;
import com.sfl.routeservice.entity.Route;

import java.util.List;

public interface RouteService {

    Route createRoute(RouteDTO dto);

    List<Route> getAllRoutes();

    Route getRouteById(Long id);

    Route updateRoute(Long id, RouteDTO dto);

    void deleteRoute(Long id);

}