package com.arden_videohub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ArdenVideoHubApplication {
    public static void main(String[] args) {
        SpringApplication.run(ArdenVideoHubApplication.class, args);
    }
}
