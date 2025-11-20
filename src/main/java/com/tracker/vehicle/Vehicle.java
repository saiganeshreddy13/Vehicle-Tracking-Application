package com.tracker.vehicle;

public class Vehicle {
    private Long id;
    private double latitude;
    private double longitude;
    private String status; // optional: e.g. "Moving", "Stopped"

    public Vehicle() {}

    public Vehicle(Long id, double latitude, double longitude, String status) {
        this.id = id;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
