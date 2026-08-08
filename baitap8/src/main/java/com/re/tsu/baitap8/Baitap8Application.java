package com.re.tsu.baitap8;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class Baitap8Application {

    public static void main(String[] args) {
        SpringApplication.run(Baitap8Application.class, args);
    }

}
