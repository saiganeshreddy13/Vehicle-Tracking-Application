package com.tracker.vehicle;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

@Service
public class VehicleTrackingService {

    private final Map<Long, Vehicle> vehicles = new ConcurrentHashMap<>();

    public VehicleTrackingService() {
        // Seed some vehicles for demo
        vehicles.put(1L, new Vehicle(1L, 17.3850, 78.4867, "Stopped"));
        vehicles.put(2L, new Vehicle(2L, 17.3900, 78.4800, "Stopped"));
        vehicles.put(3L, new Vehicle(3L, 17.3800, 78.4950, "Stopped"));
    }

    public Vehicle updateLocation(Long id, double lat, double lon) {
        Vehicle v = vehicles.get(id);
        if (v == null) {
            v = new Vehicle(id, lat, lon, "Moving");
            vehicles.put(id, v);
            return v;
        }
        v.setLatitude(lat);
        v.setLongitude(lon);
        v.setStatus("Moving");
        return v;
    }

    public Vehicle getVehicle(Long id) {
        return vehicles.get(id);
    }

    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles.values());
    }

    public Vehicle addVehicle(Long id, double lat, double lon, String status) {
        Vehicle v = new Vehicle(id, lat, lon, status);
        vehicles.put(id, v);
        return v;
    }
}
