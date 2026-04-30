package com.parking.controller;

import com.parking.model.Vehicle;
import com.parking.model.VehicleRequest;
import com.parking.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/parking")
@CrossOrigin(origins = "*")
public class ParkingController {

    @Autowired
    private ParkingService parkingService;

    // POST /api/parking/park - Park a vehicle
    @PostMapping("/park")
    public ResponseEntity<Map<String, Object>> parkVehicle(@RequestBody VehicleRequest request) {
        Map<String, Object> result = parkingService.parkVehicle(request);
        boolean success = (boolean) result.get("success");
        return success ? ResponseEntity.ok(result) : ResponseEntity.badRequest().body(result);
    }

    // GET /api/parking/vehicles - Get all vehicles
    @GetMapping("/vehicles")
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(parkingService.getAllVehicles());
    }

    // GET /api/parking/vehicles/search?q=keyword - Search vehicles
    @GetMapping("/vehicles/search")
    public ResponseEntity<List<Vehicle>> searchVehicles(@RequestParam(value = "q", defaultValue = "") String q) {
        return ResponseEntity.ok(parkingService.searchVehicles(q));
    }

    // GET /api/parking/vehicles/{id} - Get single vehicle
    @GetMapping("/vehicles/{id}")
    public ResponseEntity<?> getVehicle(@PathVariable Long id) {
        try {
            Vehicle v = parkingService.getVehicleById(id);
            return ResponseEntity.ok(v);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    // DELETE /api/parking/remove/{id} - Remove vehicle
    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Map<String, Object>> removeVehicle(@PathVariable Long id) {
        Map<String, Object> result = parkingService.removeVehicle(id);
        boolean success = (boolean) result.get("success");
        return success ? ResponseEntity.ok(result) : ResponseEntity.badRequest().body(result);
    }

    // GET /api/parking/stats - Dashboard statistics
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(parkingService.getStats());
    }

    // GET /api/parking/rules - Display rules
    @GetMapping("/rules")
    public ResponseEntity<Map<String, Object>> getRules() {
        return ResponseEntity.ok(Map.of(
            "maxHours", Vehicle.MAX_HOURS,
            "twoWheelerRate", "Rs." + (int) Vehicle.TWO_WHEELER_RATE + "/hr",
            "fourWheelerRate", "Rs." + (int) Vehicle.FOUR_WHEELER_RATE + "/hr",
            "message", "Maximum parking duration is 24 hours."
        ));
    }
}
