package com.ride.ride;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
@RestController
@RequestMapping("/api/rides")
public class RideController {
    @PostMapping("/request")
    public RideDto requestRide(@RequestBody RideDto dto) {
        // placeholder matching logic
        dto.rideId = UUID.randomUUID().toString();
        dto.status = "REQUESTED";
        return dto;
    }
}
class RideDto {
    public String rideId;
    public double sourceLat;
    public double sourceLon;
    public double destLat;
    public double destLon;
    public String status;
}
