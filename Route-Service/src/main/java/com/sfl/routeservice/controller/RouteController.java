package com.sfl.routeservice.controller;

import com.sfl.routeservice.dto.RouteDTO;
import com.sfl.routeservice.entity.Route;
import com.sfl.routeservice.service.RouteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/routes")
public class RouteController {

    private final RouteService service;

    public RouteController(RouteService service) {
        this.service = service;
    }

    @PostMapping
    public Route createRoute(@RequestBody RouteDTO dto) {
        return service.createRoute(dto);
    }

    @GetMapping
    public List<Route> getAllRoutes() {
        return service.getAllRoutes();
    }

    @GetMapping("/{id}")
    public Route getRoute(@PathVariable Long id) {
        return service.getRouteById(id);
    }

    @PutMapping("/{id}")
    public Route updateRoute(@PathVariable Long id,
                             @RequestBody RouteDTO dto) {
        return service.updateRoute(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteRoute(@PathVariable Long id) {
        service.deleteRoute(id);
        return "Route deleted successfully";
    }
}