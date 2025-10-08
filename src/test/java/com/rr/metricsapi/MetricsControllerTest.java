package com.rr.metricsapi;

import com.rr.metricsapi.service.MetricsCacheService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

//import static com.sun.org.apache.xerces.internal.impl.xpath.regex.CaseInsensitiveMap.get;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MetricsControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired private MetricsCacheService cacheService;

//    @Test
//    void testGetTopProducts() throws Exception {
//        cacheService.updateMetric("PROD001", 500.0);
//        cacheService.updateMetric("PROD002", 300.0);
//
//        mockMvc.perform(get("/metrics/top-products?limit=1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].key").value("PROD001"));
//    }
}