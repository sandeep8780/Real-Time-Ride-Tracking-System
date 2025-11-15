package com.ride.location;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.messaging.simp.SimpMessagingTemplate;
@Service
public class LocationListener {
    private final SimpMessagingTemplate simp;
    public LocationListener(SimpMessagingTemplate simp) { this.simp = simp; }
    @KafkaListener(topics = "driver-location", groupId = "location-service-group")
    public void listen(String message) {
        // broadcast to WebSocket topic
        try {
            simp.convertAndSend("/topic/driver-location", message);
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
