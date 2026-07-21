package com.sfl.routeservice.dto;

public class RouteDTO {

    private String packageId;

    private String sourceLocation;

    private String destinationLocation;

    private double distance;

    private String weather;

    private double droneRange;

    public RouteDTO() {
    }

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public String getSourceLocation() {
        return sourceLocation;
    }

    public void setSourceLocation(String sourceLocation) {
        this.sourceLocation = sourceLocation;
    }

    public String getDestinationLocation() {
        return destinationLocation;
    }

    public void setDestinationLocation(String destinationLocation) {
        this.destinationLocation = destinationLocation;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public double getDroneRange() {
        return droneRange;
    }

    public void setDroneRange(double droneRange) {
        this.droneRange = droneRange;
    }
}