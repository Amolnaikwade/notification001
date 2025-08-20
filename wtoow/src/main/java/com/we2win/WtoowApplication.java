package com.we2win;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.we2win")
public class WtoowApplication {
    public static void main(String[] args) {
        SpringApplication.run(WtoowApplication.class, args);
    }
}
