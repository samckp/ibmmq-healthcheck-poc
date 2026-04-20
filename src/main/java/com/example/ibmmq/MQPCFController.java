package com.example.ibmmq;


import com.example.ibmmq.MQPCFService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MQPCFController {

    private final MQPCFService service;

    public MQPCFController(MQPCFService service) {
        this.service = service;
    }

    @GetMapping("/mq/pcf/status")
    public String getStatus() {
        return service.getQMStatus();
    }
}