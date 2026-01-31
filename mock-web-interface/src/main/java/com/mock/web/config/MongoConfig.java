package com.mock.web.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "com.mock.web.repository")
public class MongoConfig {
    // Конфигурация MongoDB
}