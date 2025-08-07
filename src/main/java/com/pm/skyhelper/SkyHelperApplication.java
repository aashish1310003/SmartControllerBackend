package com.pm.skyhelper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SkyHelperApplication {

    public static void main(String[] args) {
        SpringApplication.run(SkyHelperApplication.class, args);
    }

}
