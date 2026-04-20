package com.example.ibmmq;

import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.stereotype.Service;

import jakarta.jms.Connection;

@Service
public class MQHealthService {

    private final CachingConnectionFactory connectionFactory;

    public MQHealthService(CachingConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    public String checkHealth() {
        try (Connection connection = connectionFactory.createConnection()) {
            connection.start();
            return "IBM MQ is UP";
        } catch (Exception e) {
            return "IBM MQ is DOWN: " + e.getMessage();
        }
    }

}
