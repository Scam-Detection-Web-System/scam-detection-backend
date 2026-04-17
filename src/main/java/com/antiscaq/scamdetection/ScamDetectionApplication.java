package com.antiscaq.scamdetection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ScamDetectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScamDetectionApplication.class, args);
    }

}
