package com.mock.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories
public class MockAdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(MockAdminApplication.class, args);
    }
}