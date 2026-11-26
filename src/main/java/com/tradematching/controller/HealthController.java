// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.tradematching.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "Trade-Matching-Engine",
                "engine", "Continuous-Double-Auction-FIFO",
                "timestamp", Instant.now().toString()
        ));
    }
}
