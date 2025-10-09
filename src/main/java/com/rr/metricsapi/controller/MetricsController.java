package com.rr.metricsapi.controller;

import com.rr.metricsapi.service.MetricsCacheService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/metrics")
public class MetricsController {
    // Implement endpoints to retrieve metrics from the cacheService
    private final MetricsCacheService cacheService;

    public MetricsController(MetricsCacheService cacheService) {
        this.cacheService = cacheService;
    }

    @GetMapping("/top-products")
    public ResponseEntity<List<Map.Entry<String, Double>>> getTopProducts(@RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(cacheService.getTopProducts(limit));
    }

    @GetMapping("/all")
    public ResponseEntity<Map<String, Double>> getAllMetrics() {
        return ResponseEntity.ok(cacheService.getAllMetrics());
    }
}
