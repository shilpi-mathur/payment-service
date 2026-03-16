package com.example.order_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class OrderApplication {

    public static void main(String[] args) {
        // Save the ApplicationContext to a variable
        ApplicationContext context = SpringApplication.run(OrderApplication.class, args);

        // Debug: list all @RestController beans
        System.out.println("====== REST Controllers Found ======");
        String[] controllers = context.getBeanNamesForAnnotation(RestController.class);
        for (String controller : controllers) {
            System.out.println(controller);
        }
        System.out.println("===================================");
    }
}