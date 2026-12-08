package com.xzcoding.ticketing_api.health;

import com.xzcoding.ticketing_api.health.dto.HealthResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/actuator")
public class HealthController {
    @GetMapping("/health")
    public ResponseEntity<HealthResponse> health(){
        HealthResponse response = new HealthResponse("UP");
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
