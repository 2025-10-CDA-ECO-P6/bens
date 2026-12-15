package com.bens.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.bens")
@EntityScan(basePackages = "com.bens.domain")
@EnableJpaRepositories(basePackages = "com.bens.infrastructure.persistence")
public class BensCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(BensCoreApplication.class, args);
    }
}