package com.rr.metricsapi.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.rr.metricsapi.service.MetricsCacheService;
import org.json.JSONObject;


@Component
public class MetricsListener {
    private final MetricsCacheService cacheService;

    public MetricsListener(MetricsCacheService cacheService) {
        this.cacheService = cacheService;
    }

    // Implement methods to listen for metric updates and update the cacheService accordingly
    @KafkaListener(topics = "order-metrics", groupId = "metrics-api")
    public void listen(String message) {
        var json = new JSONObject(message);
        var productId = json.getString("productId");
        var revenue = json.getDouble("totalRevenue");
        cacheService.updateMetric(productId, revenue);
    }
}
