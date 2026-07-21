package com.sfl.routeservice.repository;

import com.sfl.routeservice.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RouteRepository extends JpaRepository<Route, Long> {

    Optional<Route> findByPackageId(String packageId);

}