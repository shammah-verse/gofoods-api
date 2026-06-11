package com.gofoods;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class GofoodsApplication {

    public static void main(String[] args) {
        SpringApplication.run(GofoodsApplication.class, args);
    }

}
