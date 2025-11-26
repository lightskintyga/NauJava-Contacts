package ru.ivanov.NauJava.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String appVersion;

    @PostConstruct
    public void init() {
        System.out.printf("=== %s v%s запущено ===%n", appName, appVersion);
        System.out.println("PostgreSQL + JPA + Criteria API + Transactions");
    }
}