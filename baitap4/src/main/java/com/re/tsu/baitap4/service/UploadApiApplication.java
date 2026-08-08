package com.re.tsu.baitap4.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UploadApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(UploadApiApplication.class, args);
    }
    @Bean
    CommandLineRunner init(IFileStorageService storageService) {
        return (args) -> {
            storageService.init();
        };
    }
}