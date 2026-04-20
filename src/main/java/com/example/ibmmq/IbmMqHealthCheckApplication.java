package com.example.ibmmq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
public class IbmMqHealthCheckApplication {

    public static void main(String[] args) {
        SpringApplication.run(IbmMqHealthCheckApplication.class, args);
    }
}
