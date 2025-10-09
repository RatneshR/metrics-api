package com.rr.metricsapi.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static java.util.Map.Entry.comparingByValue;

@Service
public class MetricsCacheService {
    private final Map<String, Double> revenueMap = new ConcurrentHashMap<>();

    public void updateMetric(String productId, double revenue) {
        revenueMap.put(productId, revenue);
    }

    public Map<String, Double> getAllMetrics() {
        return revenueMap;
    }

    public List<Map.Entry<String, Double>> getTopProducts(int limit) {
        return revenueMap.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(limit)
                .toList();
    }
}
