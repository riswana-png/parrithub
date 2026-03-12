package com.parrothub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.parrothub")
public class ParrothubApplication {

    public static void main(String[] args) {
        SpringApplication.run(ParrothubApplication.class, args);
    }

}
