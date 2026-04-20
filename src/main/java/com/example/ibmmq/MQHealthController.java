package com.example.ibmmq;

import com.example.ibmmq.MQHealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MQHealthController {

    private final MQHealthService mqHealthService;

    public MQHealthController(MQHealthService mqHealthService) {
        this.mqHealthService = mqHealthService;
    }

    @GetMapping("/mq/health")
    public String health() {
        return mqHealthService.checkHealth();
    }
}