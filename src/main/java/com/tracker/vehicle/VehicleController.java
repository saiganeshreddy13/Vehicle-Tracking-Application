package com.tracker.vehicle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*") // allow frontend to poll
public class VehicleController {

    @Autowired
    private VehicleTrackingService service;

    // Update or create vehicle location
    @PutMapping("/{id}/location")
    public Vehicle updateLocation(
            @PathVariable Long id,
            @RequestParam double lat,
            @RequestParam double lon) {

        return service.updateLocation(id, lat, lon);
    }

    // Get all vehicles (for polling)
    @GetMapping
    public List<Vehicle> getAll() {
        return service.getAllVehicles();
    }

    // Optional: add a vehicle (useful for tests)
    @PostMapping("/{id}")
    public Vehicle add(@PathVariable Long id,
                       @RequestParam double lat,
                       @RequestParam double lon,
                       @RequestParam(required = false, defaultValue = "Stopped") String status) {
        return service.addVehicle(id, lat, lon, status);
    }
}
