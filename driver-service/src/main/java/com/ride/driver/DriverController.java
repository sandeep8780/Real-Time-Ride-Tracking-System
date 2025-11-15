package com.ride.driver;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import java.util.Map;
@RestController
@RequestMapping("/api/driver")
public class DriverController {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    @PostMapping("/location")
    public String sendLocation(@RequestBody Map<String,Object> body) {
        // expects {driverId, lat, lon, ts}
        String driverId = body.getOrDefault("driverId","unknown").toString();
        String payload = body.toString();
        kafkaTemplate.send("driver-location", driverId, payload);
        return "sent";
    }
}
