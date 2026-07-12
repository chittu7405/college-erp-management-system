package com.erp.college;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class CollegeErpApplication {
    public static void main(String[] args) {
        SpringApplication.run(CollegeErpApplication.class, args);
    }
}
